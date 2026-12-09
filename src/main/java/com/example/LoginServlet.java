package com.example;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String user = request.getParameter("username");
        String password = request.getParameter("password");
        String configuredPassword = System.getenv().getOrDefault("SHIRTSTORE_PASSWORD", "shirtadmin123");
        if ("admin".equals(user) && configuredPassword.equals(password)) {
            HttpSession session = request.getSession(true);
            request.changeSessionId();
            session.setAttribute("user", "admin");
            response.sendRedirect(request.getContextPath() + "/admin/products/read");
        } else response.sendRedirect(request.getContextPath() + "/login.jsp?error=1");
    }
}
