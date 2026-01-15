<%--
  Created by IntelliJ IDEA.
  User: madhava
  Date: 15-01-2026
  Time: 14:01
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
    <form action="<%=request.getContextPath()%>/login" method="post">
        Enter Username :
        <input type="text" name="uname" placeholder="Username">
        Enter Password  :
        <input type="password" name="password" placeholder="Password">
        <input type="submit">
    </form>
    <button onclick="window.location.href='<%= request.getContextPath() %>/createaccount.jsp'">
        Create Account
    </button>

</body>
</html>
