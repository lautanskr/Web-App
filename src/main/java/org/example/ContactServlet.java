package org.example;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/contact")
public class ContactServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String firstName = safeValue(request.getParameter("name"));
        String lastName  = safeValue(request.getParameter("last_name"));
        String email     = safeValue(request.getParameter("email"));
        String subject   = safeValue(request.getParameter("subject"));
        String message   = safeValue(request.getParameter("message"));

        // Attach form data to the request so thank-you.jsp can display it
        request.setAttribute("firstName", escapeHtml(firstName));
        request.setAttribute("lastName",  escapeHtml(lastName));
        request.setAttribute("email",     escapeHtml(email));
        request.setAttribute("subject",   escapeHtml(subject));
        request.setAttribute("message",   escapeHtml(message));

        // Forward (NOT sendRedirect) so the request attributes are preserved
        request.getRequestDispatcher("thank-you.jsp").forward(request, response);
    }

    private String safeValue(String value) {
        return value == null ? "" : value.trim();
    }

    private String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }
}