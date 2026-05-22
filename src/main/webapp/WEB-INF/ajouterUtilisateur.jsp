<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<% String PAGE_TITLE = "Ajouter un utilisateur"; %>
<%@ include file="include/header.jsp"%>

<%!
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;");
    }
%>

<section>
    <h2>Ajouter un utilisateur</h2>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <div class="error-msg"><%= esc(error) %></div>
    <%
        }
    %>

    <form method="post" action="<%= request.getContextPath() %>/Add">
        <label for="nom">Nom</label>
        <input type="text" id="nom" name="nom" placeholder="Nom" required
               value="<%= esc(request.getParameter("nom")) %>">

        <label for="prenom">Prénom</label>
        <input type="text" id="prenom" name="prenom" placeholder="Prénom" required
               value="<%= esc(request.getParameter("prenom")) %>">

        <label for="login">Login</label>
        <input type="text" id="login" name="login" placeholder="Login" required
               value="<%= esc(request.getParameter("login")) %>">

        <label for="password">Mot de passe</label>
        <input type="password" id="password" name="password"
               placeholder="Mot de passe (min. 6 caractères)" required>

        <button type="submit">Enregistrer</button>
    </form>
</section>

<%@ include file="include/footer.jsp"%>
