package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import dao.UtilisateurDao;

@WebServlet("/Delete")
public class DeleteUser extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        if (idStr != null && idStr.matches("[0-9]+")) {
            int id = Integer.parseInt(idStr);
            UtilisateurDao.supprimer(id);
            request.getSession().setAttribute("flashMessage", "Utilisateur supprimé avec succès ✓");
            request.getSession().setAttribute("flashType", "success");
        }
        response.sendRedirect(request.getContextPath() + "/List");
    }
}
