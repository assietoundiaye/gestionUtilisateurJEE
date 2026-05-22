package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import beans.Utilisateur;
import dao.UtilisateurDao;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet({"/Update", "/update"})
public class UpdateUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPDATE_USER_FORM = "/WEB-INF/modifierUtilisateur.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        if (idStr != null && idStr.matches("[0-9]+")) {
            Utilisateur utilisateur = UtilisateurDao.findById(Integer.parseInt(idStr));
            if (utilisateur != null) {
                request.setAttribute("utilisateur", utilisateur);
                request.getRequestDispatcher(UPDATE_USER_FORM).forward(request, response);
                return;
            }
        }
        response.sendRedirect(request.getContextPath() + "/List");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        if (idStr == null || !idStr.matches("[0-9]+")) {
            response.sendRedirect(request.getContextPath() + "/List");
            return;
        }

        int id        = Integer.parseInt(idStr);
        String nom    = trim(request.getParameter("nom"));
        String prenom = trim(request.getParameter("prenom"));
        String login  = trim(request.getParameter("login"));
        String password = trim(request.getParameter("password"));

        // Validation
        if (nom.isEmpty() || prenom.isEmpty() || login.isEmpty() || password.isEmpty()) {
            request.setAttribute("utilisateur", UtilisateurDao.findById(id));
            request.setAttribute("error", "Tous les champs sont obligatoires.");
            request.getRequestDispatcher(UPDATE_USER_FORM).forward(request, response);
            return;
        }
        if (UtilisateurDao.loginExiste(login, id)) {
            request.setAttribute("utilisateur", UtilisateurDao.findById(id));
            request.setAttribute("error", "Ce login est déjà utilisé.");
            request.getRequestDispatcher(UPDATE_USER_FORM).forward(request, response);
            return;
        }

        UtilisateurDao.modifier(id, nom, prenom, login, BCrypt.hashpw(password, BCrypt.gensalt(12)));
        request.getSession().setAttribute("flashMessage", "Utilisateur modifié avec succès ✓");
        request.getSession().setAttribute("flashType", "success");
        response.sendRedirect(request.getContextPath() + "/List");
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
