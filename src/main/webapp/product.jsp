<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%-- JSP directives configure encoding and enable JSTL tags. JSP comments are not sent to the browser. --%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Shirt inventory | Thread & Form</title>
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
  <header class="mb-4"><p class="text-primary fw-bold small text-uppercase">Store management</p><h1 class="fw-bold">Shirts</h1><p class="text-secondary">View shirt inventory or add a new shirt.</p></header>
  <div class="card border-0 shadow-sm mb-4"><div class="card-body p-4">
    <h2 class="h5 mb-3">Shirt list</h2>
    <%-- The GET servlet supplies the products request attribute. JSTL iterates over Java beans. --%>
    <div class="table-responsive"><table class="table table-striped table-hover align-middle mb-0">
      <thead class="table-dark"><tr><th scope="col">ID</th><th scope="col">Name</th><th scope="col">Description</th><th scope="col">Color</th><th scope="col">Chest (in.)</th><th scope="col">Price</th></tr></thead>
      <tbody>
        <c:forEach var="prod" items="${products}"><tr>
          <%-- c:out escapes database values to prevent HTML injection. --%>
          <td><c:out value="${prod.ID}"/></td><td><c:out value="${prod.name}"/></td><td><c:out value="${prod.description}"/></td><td><c:out value="${prod.color}"/></td><td><c:out value="${prod.size}"/></td><td><c:out value="${prod.price}"/></td>
        </tr></c:forEach>
        <c:if test="${empty products}"><tr><td colspan="6" class="text-center text-secondary py-4">No records to display.</td></tr></c:if>
      </tbody>
    </table></div>
  </div></div>
  <div class="card border-0 shadow-sm"><div class="card-body p-4">
    <h2 class="h5 mb-3">Add a shirt</h2>
    <%-- POST sends named fields to the servlet. Browser validation supplements server-side checks. --%>
    <form action="${pageContext.request.contextPath}/products" method="post" class="row g-3">
      <div class="col-md-6"><label class="form-label" for="name">Shirt name</label><input class="form-control" id="name" name="name" type="text" required maxlength="20"></div><div class="col-md-6"><label class="form-label" for="description">Fabric & construction details</label><input class="form-control" id="description" name="description" type="text" maxlength="500" placeholder="Fabric, blend, fit, sleeve, neckline, stitching, care"></div><div class="col-md-6"><label class="form-label" for="color">Color</label><input class="form-control" id="color" name="color" type="text" maxlength="50"></div><div class="col-md-6"><label class="form-label" for="size">Chest (in.)</label><input class="form-control" id="size" name="size" type="number" required min="10" max="60" step="any"></div><div class="col-md-6"><label class="form-label" for="price">Price</label><input class="form-control" id="price" name="price" type="number" required min="0" max="99999999" step="0.01"></div>
      <div class="col-12"><button class="btn btn-primary" type="submit">Save shirt</button></div>
    </form>
  </div></div>
</main>
<footer class="border-top bg-white py-3 text-center text-secondary small">Thread &amp; Form &middot; Java Web Application</footer>
</body>
</html>
