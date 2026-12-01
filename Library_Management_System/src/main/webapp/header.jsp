<%@ page contentType="text/html;charset=UTF-8" %>
<% if (session.getAttribute("admin") == null) { response.sendRedirect(request.getContextPath()+"/index.jsp"); return; } %>
<!DOCTYPE html><html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Library Management System</title><link rel="stylesheet" href="assets/style.css"></head><body>
<header class="top"><div class="brand">Lachoo Library</div><nav><a href="dashboard.jsp">Dashboard</a><a href="books.jsp">Books</a><a href="students.jsp">Students</a><a href="issueBook.jsp">Issue Book</a><a href="issues.jsp">Issue Records</a><a href="logout">Logout</a></nav></header><main class="wrap">
