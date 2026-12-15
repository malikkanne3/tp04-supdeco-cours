package com.supdeco.controller;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import com.supdeco.dao.CoursDAO;
import com.supdeco.model.Cours;
import com.supdeco.service.CoursService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Contrôleur (C du MVC). Déclaré dans WEB-INF/web.xml sous l'URL /cours.
 *
 *   GET  /cours                              -> liste (page 1)
 *   GET  /cours?action=liste&page=2          -> liste paginée (5 cours par page)
 *   GET  /cours?action=nouveau               -> formulaire vide
 *   GET  /cours?action=modifier&id=X         -> formulaire pré-rempli
 *   POST /cours  (action=sauvegarder)        -> crée ou modifie, puis redirige vers la liste
 *   GET  /cours?action=supprimer&id=X        -> supprime, puis redirige vers la liste
 */
public class CoursControleur extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String VUE_LISTE = "/WEB-INF/views/liste_cours.jsp";
    private static final String VUE_FORMULAIRE = "/WEB-INF/views/formulaire_cours.jsp";
    private static final String FLASH = "message";

    private CoursService service;

    @Override
    public void init() throws ServletException {
        // Un seul DAO (donc une seule "base" en mémoire) pour toute l'application
        service = new CoursService(new CoursDAO());
    }

    // ------------------------------------------------------------------ GET
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null || action.isBlank()) {
            action = "liste";
        }

        switch (action) {
            case "nouveau":
                afficherFormulaire(request, response, new Cours(), "", null,
                        entier(request.getParameter("page"), 1));
                break;
            case "modifier":
                modifier(request, response);
                break;
            case "supprimer":
                supprimer(request, response);
                break;
            case "liste":
            default:
                afficherListe(request, response);
                break;
        }
    }

    // ----------------------------------------------------------------- POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // À faire AVANT le premier getParameter() pour lire correctement les accents
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        if (!"sauvegarder".equals(request.getParameter("action"))) {
            response.sendRedirect(urlListe(request, 1));
            return;
        }
        sauvegarder(request, response);
    }

    // ------------------------------------------------------------- Actions
    private void afficherListe(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int page = service.normaliserPage(entier(request.getParameter("page"), 1));

        // Message "flash" : affiché une seule fois puis effacé de la session
        HttpSession session = request.getSession();
        request.setAttribute("message", session.getAttribute(FLASH));
        session.removeAttribute(FLASH);

        request.setAttribute("cours", service.listerPage(page));
        request.setAttribute("pageCourante", page);
        request.setAttribute("totalPages", service.nombrePages());
        request.setAttribute("totalCours", service.total());
        request.setAttribute("taillePage", CoursService.TAILLE_PAGE);

        request.getRequestDispatcher(VUE_LISTE).forward(request, response);
    }

    private void modifier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = entier(request.getParameter("id"), 0);
        int page = entier(request.getParameter("page"), 1);

        Optional<Cours> cours = service.trouver(id);
        if (cours.isEmpty()) {
            request.getSession().setAttribute(FLASH, "Cours introuvable (id=" + id + ").");
            response.sendRedirect(urlListe(request, page));
            return;
        }
        afficherFormulaire(request, response, cours.get(),
                String.valueOf(cours.get().getCredits()), null, page);
    }

    private void sauvegarder(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = entier(request.getParameter("id"), 0);
        int page = entier(request.getParameter("page"), 1);
        String code = nettoyer(request.getParameter("code"));
        String intitule = nettoyer(request.getParameter("intitule"));
        String creditsSaisis = nettoyer(request.getParameter("credits"));
        String enseignant = nettoyer(request.getParameter("enseignant"));

        // Crédits non numériques => 0 => rejeté par la validation du service
        int credits = entier(creditsSaisis, 0);

        Cours cours = new Cours(id, code, intitule, credits, enseignant);
        List<String> erreurs = service.valider(cours);

        if (!erreurs.isEmpty()) {
            // On réaffiche le formulaire avec les erreurs et les valeurs saisies
            afficherFormulaire(request, response, cours, creditsSaisis, erreurs, page);
            return;
        }

        boolean creation = (id == 0);
        service.sauvegarder(cours);

        request.getSession().setAttribute(FLASH, creation
                ? "Cours « " + code + " » ajouté."
                : "Cours « " + code + " » modifié.");

        // Après une création, on va sur la dernière page pour voir le nouveau cours
        int pageCible = creation ? service.nombrePages() : page;

        // Post/Redirect/Get : évite le double envoi du formulaire au rafraîchissement
        response.sendRedirect(urlListe(request, pageCible));
    }

    private void supprimer(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = entier(request.getParameter("id"), 0);
        int page = entier(request.getParameter("page"), 1);

        Optional<Cours> cours = service.trouver(id);
        if (cours.isPresent() && service.supprimer(id)) {
            request.getSession().setAttribute(FLASH, "Cours « " + cours.get().getCode() + " » supprimé.");
        } else {
            request.getSession().setAttribute(FLASH, "Cours introuvable (id=" + id + ").");
        }
        // Si la page n'existe plus (dernier élément supprimé), la liste se recale seule
        response.sendRedirect(urlListe(request, page));
    }

    // ------------------------------------------------------------- Helpers
    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response,
                                    Cours cours, String creditsValeur, List<String> erreurs, int page)
            throws ServletException, IOException {

        request.setAttribute("cours", cours);
        request.setAttribute("creditsValeur", "0".equals(creditsValeur) ? "" : creditsValeur);
        request.setAttribute("erreurs", erreurs);
        request.setAttribute("pageRetour", page);
        request.setAttribute("titre", cours.getId() == 0 ? "Nouveau cours" : "Modifier le cours");

        request.getRequestDispatcher(VUE_FORMULAIRE).forward(request, response);
    }

    private static String urlListe(HttpServletRequest request, int page) {
        return request.getContextPath() + "/cours?action=liste&page=" + page;
    }

    private static String nettoyer(String s) {
        return s == null ? "" : s.trim();
    }

    private static int entier(String s, int parDefaut) {
        try {
            return Integer.parseInt(s == null ? "" : s.trim());
        } catch (NumberFormatException e) {
            return parDefaut;
        }
    }
}
