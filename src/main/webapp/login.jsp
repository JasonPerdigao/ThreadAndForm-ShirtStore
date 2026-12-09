<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%-- JSP directives configure encoding and enable JSTL tags. JSP comments are not sent to the browser. --%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Sign in | Thread & Form</title>
  <%-- Bootstrap provides responsive grids, cards, forms and utility classes. --%>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
</head>
<body class="bg-body-tertiary d-flex flex-column min-vh-100">

<main class="container py-5 flex-grow-1">
  <%-- Bootstrap grid centers the login card and adapts to small screens. --%>
  <div class="row justify-content-center"><div class="col-md-7 col-lg-5">
    <div class="card border-0 shadow-sm rounded-4"><div class="card-body p-4 p-md-5">
      <p class="text-primary fw-bold text-uppercase small">THREAD & FORM</p>
      <h1 class="h2 fw-bold">Welcome back</h1><p class="text-secondary">Sign in to manage your store.</p>
      <%-- LoginServlet redirects with error=1 when authentication fails. --%>
      <c:if test="${param.error eq '1'}"><div class="alert alert-danger" role="alert">Invalid username or password.</div></c:if>
      <%-- Field names must match the parameters read by LoginServlet. --%>
      <form action="${pageContext.request.contextPath}/login" method="post">
        <div class="mb-3"><label class="form-label" for="username">Username</label><input class="form-control" id="username" name="username" autocomplete="username" required></div>
        <div class="mb-4"><label class="form-label" for="password">Password</label><input class="form-control" id="password" type="password" name="password" autocomplete="current-password" required></div>
        <button class="btn btn-primary w-100" type="submit">Sign in</button>
      </form>
    </div></div>
  </div></div>
</main>
<footer class="border-top bg-white py-3 text-center text-secondary small">Thread &amp; Form &middot; Java Web Application</footer>
</body>
</html>
