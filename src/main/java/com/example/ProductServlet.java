package com.example;
import entity.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    private final ProductDAO dao = new ProductDAO();
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("products", dao.getAll());
        req.getRequestDispatcher("/product.jsp").forward(req,resp);
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name=req.getParameter("name"), desc=req.getParameter("description"), color=req.getParameter("color");
        double size, price;
        try { size=Double.parseDouble(req.getParameter("size")); price=Double.parseDouble(req.getParameter("price")); }
        catch (RuntimeException e) { resp.sendError(400,"Invalid size or price"); return; }
        if (name==null || name.isBlank() || name.length()>20 || desc==null || desc.length()>500 || color==null || color.length()>50 || !Double.isFinite(size) || !Double.isFinite(price) || size<10 || size>60 || price<0 || size>99999999 || price>99999999) { resp.sendError(400,"Invalid product"); return; }
        dao.insert(new Product(0,name,desc,color,size,price));
        resp.sendRedirect(req.getContextPath()+"/products");
    }
}
