package com.supdeco.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.supdeco.dao.CoursDAO;
import com.supdeco.model.Cours;

/** Logique métier : validation, pagination, règles d'unicité. */
public class CoursService {

    public static final int TAILLE_PAGE = 5;
    public static final int CREDITS_MIN = 1;
    public static final int CREDITS_MAX = 30;

    private final CoursDAO dao;

    public CoursService(CoursDAO dao) {
        this.dao = dao;
    }

    public List<Cours> lister() {
        return dao.findAll();
    }

    public int total() {
        return dao.count();
    }

    /** Nombre de pages (au moins 1, même si la liste est vide). */
    public int nombrePages() {
        int total = dao.count();
        return Math.max(1, (int) Math.ceil(total / (double) TAILLE_PAGE));
    }

    /** Ramène un numéro de page quelconque dans l'intervalle [1 ; nombrePages]. */
    public int normaliserPage(int page) {
        return Math.min(Math.max(page, 1), nombrePages());
    }

    /** Retourne les cours de la page demandée (numérotation à partir de 1). */
    public List<Cours> listerPage(int page) {
        List<Cours> tous = dao.findAll();
        int p = normaliserPage(page);
        int debut = (p - 1) * TAILLE_PAGE;
        int fin = Math.min(debut + TAILLE_PAGE, tous.size());
        if (debut >= tous.size()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(tous.subList(debut, fin));
    }

    public Optional<Cours> trouver(int id) {
        return dao.findById(id);
    }

    /** Retourne la liste des erreurs de validation (vide si le cours est valide). */
    public List<String> valider(Cours c) {
        List<String> erreurs = new ArrayList<>();

        if (estVide(c.getCode())) {
            erreurs.add("Le code est obligatoire.");
        } else {
            Optional<Cours> existant = dao.findByCode(c.getCode());
            if (existant.isPresent() && existant.get().getId() != c.getId()) {
                erreurs.add("Le code « " + c.getCode() + " » existe déjà.");
            }
        }
        if (estVide(c.getIntitule())) {
            erreurs.add("L'intitulé est obligatoire.");
        }
        if (c.getCredits() < CREDITS_MIN || c.getCredits() > CREDITS_MAX) {
            erreurs.add("Les crédits doivent être un nombre entier entre "
                    + CREDITS_MIN + " et " + CREDITS_MAX + ".");
        }
        if (estVide(c.getEnseignant())) {
            erreurs.add("L'enseignant est obligatoire.");
        }
        return erreurs;
    }

    /** Enregistre le cours (création ou modification). À appeler après valider(). */
    public Cours sauvegarder(Cours c) {
        return dao.save(c);
    }

    public boolean supprimer(int id) {
        return dao.delete(id);
    }

    private static boolean estVide(String s) {
        return s == null || s.trim().isEmpty();
    }
}
