package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import dao.UtilisateurDao;

@WebServlet("/List")
public class ListUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String LIST_USER_VIEW = "/WEB-INF/listerUtilisateur.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Flash message
        String flash = (String) request.getSession().getAttribute("flashMessage");
        String flashType = (String) request.getSession().getAttribute("flashType");
        if (flash != null) {
            request.setAttribute("flashMessage", flash);
            request.setAttribute("flashType", flashType);
            request.getSession().removeAttribute("flashMessage");
            request.getSession().removeAttribute("flashType");
        }

        String recherche = request.getParameter("recherche");

        if (recherche != null && !recherche.trim().isEmpty()) {
            request.setAttribute("utilisateurs", UtilisateurDao.rechercher(recherche.trim()));
            request.setAttribute("recherche", recherche.trim());
        } else {
            request.setAttribute("utilisateurs", UtilisateurDao.lister());
        }

        request.getRequestDispatcher(LIST_USER_VIEW).forward(request, response);
    }
}
