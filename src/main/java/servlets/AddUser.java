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

@WebServlet("/Add")
public class AddUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String ADD_USER_FORM = "/WEB-INF/ajouterUtilisateur.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        getServletContext().getRequestDispatcher(ADD_USER_FORM).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nom      = trim(request.getParameter("nom"));
        String prenom   = trim(request.getParameter("prenom"));
        String login    = trim(request.getParameter("login"));
        String password = trim(request.getParameter("password"));

        // Validation
        if (nom.isEmpty() || prenom.isEmpty() || login.isEmpty() || password.isEmpty()) {
            request.setAttribute("error", "Tous les champs sont obligatoires.");
            request.getRequestDispatcher(ADD_USER_FORM).forward(request, response);
            return;
        }
        if (UtilisateurDao.loginExiste(login, -1)) {
            request.setAttribute("error", "Ce login est déjà utilisé.");
            request.getRequestDispatcher(ADD_USER_FORM).forward(request, response);
            return;
        }

        UtilisateurDao.ajouter(new Utilisateur(nom, prenom, login, BCrypt.hashpw(password, BCrypt.gensalt(12))));
        request.getSession().setAttribute("flashMessage", "Utilisateur ajouté avec succès ✓");
        request.getSession().setAttribute("flashType", "success");
        response.sendRedirect(request.getContextPath() + "/List");
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
