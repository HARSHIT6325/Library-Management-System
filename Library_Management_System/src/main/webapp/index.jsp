<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Library Admin Login</title><link rel="stylesheet" href="assets/style.css"></head><body>
<div class="wrap" style="max-width:460px;margin-top:8vh"><div class="panel"><h1>Library Management System</h1><p class="muted">Administrator sign in</p>
<% if (request.getAttribute("error") != null) { %><p class="error"><%= request.getAttribute("error") %></p><% } %>
<form method="post" action="login"><label>Username</label><input name="username" required autocomplete="username"><label>Password</label><input type="password" name="password" required autocomplete="current-password"><p><button type="submit">Login</button></p></form>
<p class="muted">Demo credentials: admin / admin123</p></div></div></body></html>
