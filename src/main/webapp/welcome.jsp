<%--
  Created by IntelliJ IDEA.
  User: madhava
  Date: 15-01-2026
  Time: 13:59
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    response.setHeader("Cache-Control","no-cache,no-store,must-revalidate");
    response.setHeader("Pragma","no-cache");
    response.setHeader("Expires","0");
%>
<%
    if(session.getAttribute("uname")==null)
    {
        response.sendRedirect("login.jsp");
    }
%>
Welcome...<%=session.getAttribute("uname")%>
<a href="videos.jsp">Link</a>
<form action="<%=request.getContextPath()%>/logout"><input type="submit" value="Logout" placeholder="Logout" name="Logout"> </form>
</body>
</html>
