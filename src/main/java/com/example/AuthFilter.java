package com.example;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebFilter("/*")
public class AuthFilter implements Filter {
    @Override public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req=(HttpServletRequest)request; HttpServletResponse resp=(HttpServletResponse)response;
        String path=req.getServletPath(); HttpSession session=req.getSession(false);
        boolean publicPath = path.equals("/login") || path.equals("/login.jsp") || path.equals("/shirt.jsp") || path.equals("/order.jsp") || path.equals("/calculateDiscount") || path.startsWith("/css/") || path.startsWith("/assets/");
        if (publicPath || (session != null && "admin".equals(session.getAttribute("user")))) chain.doFilter(request,response);
        else resp.sendRedirect(req.getContextPath()+"/login.jsp");
    }
}
