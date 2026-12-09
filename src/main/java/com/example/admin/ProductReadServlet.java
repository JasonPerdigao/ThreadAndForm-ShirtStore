package com.example.admin;
import entity.*; import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import java.io.IOException;
@WebServlet("/admin/products/read")
public class ProductReadServlet extends HttpServlet { private final ProductsDAO dao=new ProductsDAO();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{load(r,s);}
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{load(r,s);}
 private void load(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{try{r.setAttribute("products",dao.findAll());r.getRequestDispatcher("/product_read.jsp").forward(r,s);}catch(Exception e){throw new ServletException("Unable to read products from Derby.",e);}}
}
