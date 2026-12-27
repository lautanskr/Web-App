package org.example;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Note: Use "javax.servlet.*" instead of "jakarta.servlet.*" if using Tomcat 9 or older.

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Read data sent from the HTML form
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        // 2. Set the response type to HTML
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // 3. Validate and display the output
        out.println("<html><body>");
        if ("admin".equals(user) && "1234".equals(pass)) {
            out.println("<h2 style='color:green;'>Login Successful!</h2>");
            out.println("<p>Welcome, <b>" + user + "</b>.</p>");
        } else {
            out.println("<h2 style='color:red;'>Invalid Username or Password!</h2>");
            out.println("<a href='login.html'>Try Again</a>");
        }
        out.println("</body></html>");
    }
}