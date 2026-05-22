<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="beans.Utilisateur"%>
<% String PAGE_TITLE = "Modifier un utilisateur"; %>
<%@ include file="include/header.jsp"%>

<%!
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;");
    }
%>

<section>
    <h2>Modifier un utilisateur</h2>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <div class="error-msg"><%= esc(error) %></div>
    <%
        }
        Utilisateur u = (Utilisateur) request.getAttribute("utilisateur");
    %>

    <form method="post" action="<%= request.getContextPath() %>/Update">
        <input type="hidden" name="id" value="<%= u != null ? u.getId() : "" %>">

        <label for="nom">Nom</label>
        <input type="text" id="nom" name="nom" required
               value="<%= u != null ? esc(u.getNom()) : "" %>">

        <label for="prenom">Prénom</label>
        <input type="text" id="prenom" name="prenom" required
               value="<%= u != null ? esc(u.getPrenom()) : "" %>">

        <label for="login">Login</label>
        <input type="text" id="login" name="login" required
               value="<%= u != null ? esc(u.getLogin()) : "" %>">

        <label for="password">Nouveau mot de passe</label>
        <input type="password" id="password" name="password"
               placeholder="Nouveau mot de passe (min. 6 caractères)" required>

        <button type="submit">Modifier</button>
    </form>
</section>

<%@ include file="include/footer.jsp"%>
