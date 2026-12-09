<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%-- JSP directives configure encoding and enable JSTL tags. JSP comments are not sent to the browser. --%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Order summary | Thread & Form</title>
  <%-- Bootstrap provides responsive grids, cards, forms and utility classes. --%>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
</head>
<body class="bg-body-tertiary d-flex flex-column min-vh-100">
<%-- Context-relative links work even when the WAR is deployed under /shirtstore. --%>
<nav class="navbar navbar-dark bg-dark shadow-sm">
  <div class="container py-2 d-flex flex-wrap gap-3">
    <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/index.jsp">THREAD & FORM</a>
    <div class="d-flex flex-wrap align-items-center gap-3">
      <a class="text-white text-decoration-none" href="${pageContext.request.contextPath}/shirt.jsp">Order</a>
      <a class="text-white text-decoration-none" href="${pageContext.request.contextPath}/customers">Customers</a>
      <a class="text-white text-decoration-none" href="${pageContext.request.contextPath}/products">Shirts</a>
      <%-- POST invokes LogoutServlet rather than changing session state through a GET link. --%>
      <form action="${pageContext.request.contextPath}/logout" method="post" class="m-0"><button class="btn btn-outline-light btn-sm" type="submit">Logout</button></form>
    </div>
  </div>
</nav>
<main class="container py-5 flex-grow-1">
  <div class="row justify-content-center"><div class="col-lg-7"><div class="card border-0 shadow-sm rounded-4"><div class="card-body p-4 p-md-5">
    <p class="text-primary fw-bold small text-uppercase">Order calculation</p><h1 class="fw-bold mb-4">Order summary</h1>
    <%-- DiscountServlet forwards formatted price and discount values as request attributes. --%>
    <c:choose><c:when test="${not empty totalPrice}">
      <dl class="row"><dt class="col-7 text-secondary fw-normal">Original total</dt><dd class="col-5 text-end">$<c:out value="${originalPrice}"/></dd><dt class="col-7 text-secondary fw-normal">Discount applied</dt><dd class="col-5 text-end"><c:out value="${discountPercent}"/>%</dd></dl>
      <div class="bg-body-tertiary rounded-3 p-4 mb-4"><p class="text-secondary mb-1">Final price</p><p class="display-5 fw-bold text-success mb-0">$<c:out value="${totalPrice}"/></p></div>
    </c:when><c:otherwise>
      <%-- Direct navigation has no calculated request attributes. --%>
      <div class="alert alert-warning">No order has been calculated yet.</div>
    </c:otherwise></c:choose>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/shirt.jsp">Return to shirt</a>
  </div></div></div></div>
</main>
<footer class="border-top bg-white py-3 text-center text-secondary small">Thread &amp; Form &middot; Java Web Application</footer>
</body>
</html>
