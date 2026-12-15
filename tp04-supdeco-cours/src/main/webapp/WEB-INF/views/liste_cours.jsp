<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.supdeco.model.Cours" %>
<%@ page import="com.supdeco.util.Html" %>
<%
    @SuppressWarnings("unchecked")
    List<Cours> listeCours = (List<Cours>) request.getAttribute("cours");
    int pageCourante = (Integer) request.getAttribute("pageCourante");
    int totalPages   = (Integer) request.getAttribute("totalPages");
    int totalCours   = (Integer) request.getAttribute("totalCours");
    int taillePage   = (Integer) request.getAttribute("taillePage");
    String message   = (String) request.getAttribute("message");
    String ctx       = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Cours - Supdeco</title>
    <link rel="stylesheet" href="<%= ctx %>/css/style.css">
</head>
<body>
<header>
    <h1>🎓 Gestion des cours - Supdeco</h1>
    <p>Application MVC : Contrôleur (servlet) &rarr; Service &rarr; DAO &rarr; Vue (JSP)</p>
</header>

<div class="carte">
    <% if (message != null) { %>
        <div class="alerte-ok"><%= Html.e(message) %></div>
    <% } %>

    <div class="barre">
        <strong><%= totalCours %> cours au total</strong>
        <a class="btn btn-primaire" href="<%= ctx %>/cours?action=nouveau&amp;page=<%= pageCourante %>">+ Nouveau cours</a>
    </div>

    <table>
        <thead>
        <tr>
            <th class="num">ID</th>
            <th>Code</th>
            <th>Intitulé</th>
            <th class="num">Crédits</th>
            <th>Enseignant</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <% if (listeCours == null || listeCours.isEmpty()) { %>
            <tr><td colspan="6" class="vide">Aucun cours enregistré.</td></tr>
        <% } else {
               for (Cours c : listeCours) { %>
            <tr>
                <td class="num"><%= c.getId() %></td>
                <td><strong><%= Html.e(c.getCode()) %></strong></td>
                <td><%= Html.e(c.getIntitule()) %></td>
                <td class="num"><%= c.getCredits() %></td>
                <td><%= Html.e(c.getEnseignant()) %></td>
                <td class="actions">
                    <a class="btn btn-modifier"
                       href="<%= ctx %>/cours?action=modifier&amp;id=<%= c.getId() %>&amp;page=<%= pageCourante %>">Modifier</a>
                    <a class="btn btn-supprimer"
                       href="<%= ctx %>/cours?action=supprimer&amp;id=<%= c.getId() %>&amp;page=<%= pageCourante %>"
                       onclick="return confirm('Supprimer ce cours ?');">Supprimer</a>
                </td>
            </tr>
        <%     }
           } %>
        </tbody>
    </table>

    <%-- BONUS : pagination (5 cours par page) --%>
    <% if (totalPages > 1) { %>
    <nav class="pagination" aria-label="Pagination">
        <% if (pageCourante > 1) { %>
            <a href="<%= ctx %>/cours?action=liste&amp;page=<%= pageCourante - 1 %>">&laquo; Précédent</a>
        <% } else { %>
            <span class="inactif">&laquo; Précédent</span>
        <% } %>

        <% for (int p = 1; p <= totalPages; p++) {
               if (p == pageCourante) { %>
            <span class="courante"><%= p %></span>
        <%     } else { %>
            <a href="<%= ctx %>/cours?action=liste&amp;page=<%= p %>"><%= p %></a>
        <%     }
           } %>

        <% if (pageCourante < totalPages) { %>
            <a href="<%= ctx %>/cours?action=liste&amp;page=<%= pageCourante + 1 %>">Suivant &raquo;</a>
        <% } else { %>
            <span class="inactif">Suivant &raquo;</span>
        <% } %>
    </nav>
    <% } %>
    <p class="info">Page <%= pageCourante %> / <%= totalPages %> (<%= taillePage %> cours par page)</p>
</div>
</body>
</html>
