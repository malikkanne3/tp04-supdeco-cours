<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.supdeco.model.Cours" %>
<%@ page import="com.supdeco.util.Html" %>
<%
    Cours cours        = (Cours) request.getAttribute("cours");
    String creditsVal  = (String) request.getAttribute("creditsValeur");
    @SuppressWarnings("unchecked")
    List<String> erreurs = (List<String>) request.getAttribute("erreurs");
    int pageRetour     = (Integer) request.getAttribute("pageRetour");
    String titre       = (String) request.getAttribute("titre");
    String ctx         = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><%= Html.e(titre) %> - Supdeco</title>
    <link rel="stylesheet" href="<%= ctx %>/css/style.css">
</head>
<body>
<header>
    <h1>🎓 <%= Html.e(titre) %></h1>
    <p>Tous les champs sont obligatoires.</p>
</header>

<div class="carte">
    <% if (erreurs != null && !erreurs.isEmpty()) { %>
        <div class="alerte-erreur">
            <ul>
                <% for (String e : erreurs) { %>
                    <li><%= Html.e(e) %></li>
                <% } %>
            </ul>
        </div>
    <% } %>

    <form class="formulaire" method="post" action="<%= ctx %>/cours" accept-charset="UTF-8">
        <input type="hidden" name="action" value="sauvegarder">
        <input type="hidden" name="id" value="<%= cours.getId() %>">
        <input type="hidden" name="page" value="<%= pageRetour %>">

        <label for="code">Code *</label>
        <input type="text" id="code" name="code" maxlength="20" value="<%= Html.e(cours.getCode()) %>">

        <label for="intitule">Intitulé *</label>
        <input type="text" id="intitule" name="intitule" maxlength="150" value="<%= Html.e(cours.getIntitule()) %>">

        <label for="credits">Crédits *</label>
        <input type="number" id="credits" name="credits" min="1" max="30" value="<%= Html.e(creditsVal) %>">

        <label for="enseignant">Enseignant *</label>
        <input type="text" id="enseignant" name="enseignant" maxlength="100" value="<%= Html.e(cours.getEnseignant()) %>">

        <div class="boutons">
            <button type="submit" class="btn btn-primaire">Enregistrer</button>
            <a class="btn btn-neutre" href="<%= ctx %>/cours?action=liste&amp;page=<%= pageRetour %>">Annuler</a>
        </div>
    </form>
</div>
</body>
</html>
