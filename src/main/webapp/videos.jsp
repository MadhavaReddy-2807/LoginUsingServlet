<%--
  Created by IntelliJ IDEA.
  User: madhava
  Date: 15-01-2026
  Time: 14:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    if(session.getAttribute("uname")==null)
    {
        response.sendRedirect("login.jsp");
    }
%>
</body>
</html>
