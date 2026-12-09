<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%-- JSP directives configure encoding and enable JSTL tags. JSP comments are not sent to the browser. --%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Customer management | Thread & Form</title>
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
      <a class="text-white text-decoration-none" href="${pageContext.request.contextPath}/products">Products</a>
      <%-- POST invokes LogoutServlet rather than changing session state through a GET link. --%>
      <form action="${pageContext.request.contextPath}/logout" method="post" class="m-0"><button class="btn btn-outline-light btn-sm" type="submit">Logout</button></form>
    </div>
  </div>
</nav>
<main class="container py-5 flex-grow-1">
  <header class="mb-4"><p class="text-primary fw-bold small text-uppercase">Store management</p><h1 class="fw-bold">Customers</h1><p class="text-secondary">View existing records or add a new customer.</p></header>
  <div class="card border-0 shadow-sm mb-4"><div class="card-body p-4">
    <h2 class="h5 mb-3">Customer list</h2>
    <%-- The GET servlet supplies the customers request attribute. JSTL iterates over Java beans. --%>
    <div class="table-responsive"><table class="table table-striped table-hover align-middle mb-0">
      <thead class="table-dark"><tr><th scope="col">ID</th><th scope="col">First name</th><th scope="col">Last name</th></tr></thead>
      <tbody>
        <c:forEach var="cust" items="${customers}"><tr>
          <%-- c:out escapes database values to prevent HTML injection. --%>
          <td><c:out value="${cust.ID}"/></td><td><c:out value="${cust.firstName}"/></td><td><c:out value="${cust.lastName}"/></td>
        </tr></c:forEach>
        <c:if test="${empty customers}"><tr><td colspan="3" class="text-center text-secondary py-4">No records to display.</td></tr></c:if>
      </tbody>
    </table></div>
  </div></div>
  <div class="card border-0 shadow-sm"><div class="card-body p-4">
    <h2 class="h5 mb-3">Add new customer</h2>
    <%-- POST sends named fields to the servlet. Browser validation supplements server-side checks. --%>
    <form action="${pageContext.request.contextPath}/customers" method="post" class="row g-3">
      <div class="col-md-6"><label class="form-label" for="firstName">First name</label><input class="form-control" id="firstName" name="firstName" type="text" required maxlength="20"></div><div class="col-md-6"><label class="form-label" for="lastName">Last name</label><input class="form-control" id="lastName" name="lastName" type="text" required maxlength="20"></div>
      <div class="col-12"><button class="btn btn-primary" type="submit">Save Customer</button></div>
    </form>
  </div></div>
</main>
<footer class="border-top bg-white py-3 text-center text-secondary small">Thread &amp; Form &middot; Java Web Application</footer>
</body>
</html>
