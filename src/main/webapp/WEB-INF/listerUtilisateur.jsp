<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, beans.Utilisateur"%>
<% String PAGE_TITLE = "Liste des utilisateurs"; %>
<%@ include file="include/header.jsp"%>

<section>
    <h1>Liste des utilisateurs</h1>

    <%
        String flash = (String) request.getAttribute("flashMessage");
        String flashType = (String) request.getAttribute("flashType");
        if (flash != null) {
    %>
        <div class="flash-msg flash-<%= flashType %>"><%= flash %></div>
    <%
        }
    %>

    <form method="get" action="<%= request.getContextPath() %>/List" class="search-form">
        <input type="text" name="recherche" placeholder="Rechercher par nom, prénom ou login..."
               value="<%= request.getAttribute("recherche") != null ? request.getAttribute("recherche") : "" %>">
        <button type="submit">Rechercher</button>
        <% if (request.getAttribute("recherche") != null) { %>
            <a href="<%= request.getContextPath() %>/List" class="btn-reset">Réinitialiser</a>
        <% } %>
    </form>

    <%
        List<Utilisateur> utilisateurs = (List<Utilisateur>) request.getAttribute("utilisateurs");
        if (utilisateurs == null || utilisateurs.isEmpty()) {
    %>
        <p class="empty">La liste des utilisateurs est vide !</p>
    <%
        } else {
    %>
        <table>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Login</th>
                <th>Mot de passe</th>
                <th colspan="2">Actions</th>
            </tr>
            <%
                for (Utilisateur u : utilisateurs) {
                    String nom    = u.getNom()    != null ? u.getNom().replace("&","&amp;").replace("<","&lt;").replace(">","&gt;") : "";
                    String prenom = u.getPrenom() != null ? u.getPrenom().replace("&","&amp;").replace("<","&lt;").replace(">","&gt;") : "";
                    String login  = u.getLogin()  != null ? u.getLogin().replace("&","&amp;").replace("<","&lt;").replace(">","&gt;") : "";
            %>
                <tr>
                    <td><%= u.getId() %></td>
                    <td><%= nom %></td>
                    <td><%= prenom %></td>
                    <td><%= login %></td>
                    <td>••••••••</td>
                    <td>
                        <a class="btn-update" href="<%= request.getContextPath() %>/Update?id=<%= u.getId() %>">Modifier</a>
                    </td>
                    <td>
                        <form method="post" action="<%= request.getContextPath() %>/Delete"
                              onsubmit="return confirm('Voulez-vous vraiment supprimer cet utilisateur ?')">
                            <input type="hidden" name="id" value="<%= u.getId() %>">
                            <button type="submit" class="btn-delete">Supprimer</button>
                        </form>
                    </td>
                </tr>
            <%
                }
            %>
        </table>
    <%
        }
    %>
</section>

<%@ include file="include/footer.jsp"%>
