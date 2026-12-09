package com.example.admin;
import entity.*; import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import java.io.IOException;
@WebServlet("/admin/products/delete")
public class ProductDeleteServlet extends HttpServlet { private final ProductsDAO dao=new ProductsDAO();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{try{String id=r.getParameter("id");if(id!=null)r.setAttribute("product",dao.findById(Integer.parseInt(id)).orElse(null));r.getRequestDispatcher("/product_delete.jsp").forward(r,s);}catch(Exception e){throw new ServletException(e);}}
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{try{dao.delete(Integer.parseInt(r.getParameter("product_id")));s.sendRedirect(r.getContextPath()+"/admin/products/read?message=deleted");}catch(Exception e){throw new ServletException("Unable to delete product.",e);}}
}
