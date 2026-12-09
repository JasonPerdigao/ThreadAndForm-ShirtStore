package com.example.admin;
import entity.*; import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import java.io.IOException;
@WebServlet("/admin/products/update")
public class ProductUpdateServlet extends HttpServlet { private final ProductsDAO dao=new ProductsDAO();
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{try{String id=r.getParameter("id");if(id!=null)r.setAttribute("product",dao.findById(Integer.parseInt(id)).orElse(null));r.getRequestDispatcher("/product_update.jsp").forward(r,s);}catch(Exception e){throw new ServletException(e);}}
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws ServletException,IOException{try{Products p=ProductCreateServlet.read(r);p.setProductId(Integer.parseInt(r.getParameter("product_id")));dao.update(p);s.sendRedirect(r.getContextPath()+"/admin/products/read?message=updated");}catch(Exception e){r.setAttribute("error",e.getMessage());try{r.setAttribute("product",dao.findById(Integer.parseInt(r.getParameter("product_id"))).orElse(null));r.getRequestDispatcher("/product_update.jsp").forward(r,s);}catch(Exception nested){throw new ServletException(nested);}}}
}
