package com.example.admin;
import entity.*; import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.*; import java.io.IOException; import java.math.BigDecimal;
@WebServlet("/admin/products/create")
public class ProductCreateServlet extends HttpServlet {
 private final ProductsDAO dao = new ProductsDAO();
 protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{req.getRequestDispatcher("/product_create.jsp").forward(req,resp);}
 protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{try{dao.create(read(req));resp.sendRedirect(req.getContextPath()+"/admin/products/read?message=created");}catch(Exception e){req.setAttribute("error",e.getMessage());doGet(req,resp);}}
 static Products read(HttpServletRequest r){String name=r.getParameter("product_name"); if(name==null||name.isBlank()||name.length()>100)throw new IllegalArgumentException("Product name is required (100 characters maximum)."); double size=Double.parseDouble(r.getParameter("product_size")); BigDecimal price=new BigDecimal(r.getParameter("product_price")); if(size<10||size>60||price.signum()<0)throw new IllegalArgumentException("Chest measurement must be between 10 and 60 inches, and price cannot be negative."); Products p=new Products();p.setProductName(name.trim());p.setProductDescription(r.getParameter("product_description"));p.setProductColor(r.getParameter("product_color"));p.setProductSize(size);p.setProductPrice(price);return p;}
}
