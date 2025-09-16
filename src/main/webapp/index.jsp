<html>
<body>
<%--
    <form action = "submitForm" method = "post">
        <input type = "text" name = "search1" placeholder = "Search" />
        <input type = "text" name = "search1"/>
    </form>
--%>

<%--
    <form action="login" method="post">
        Name:<input type="text" name="userName"/><br/>
        Password:<input type="password" name="userPass"/><br/>
        <input type="submit" value="login"/>
    </form>
--%>

<%--
    <form action = "search" method = "GET">
        <input type = "text" name = "name"><br/><br/>
        <input type = "submit" value = "search">
    </form>
--%>

<%--
    <form action = "user" method = "get">
        Email: <input type = "email" name = "email"><br/><br/>
        <input type = "submit" value = "Submit">
    </form>

    <form action = "user/insert" method = "post">
        Email: <input type = "email" name = "email"><br/><br/>
        Name: <input type = "text" name = "name"><br/><br/>
        Password: <input type = "password" name = "password"><br/><br/>
        <input type = "submit" value = "Submit">
    </form>

    <form action = "user/delete" method = "post">
        Email: <input type = "email" name = "email"><br/><br/>
        <input type = "submit" value = "Submit">
    </form>
--%>

<%--
    <form action="/session" method="get">
        <input type="submit" value="Track Session" />
    </form>
--%>

    <h2>Welcome</h2>
    <form action="welcome.jsp" method = "get">
        Email:<input type = "email" name = "email"><br/><br/>
        <input type="submit" value = "Click here"/>
    </form>

<%--
    <%="Welcome to JSP"%>

    <%
        System.out.println();
        for(int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        method();
    %>

    <%@ page import = "javax.servlet.http.HttpServlet" %>
    <%@ page import = "javax.servlet.http.HttpServletRequest" %>
    <%@ page import = "javax.servlet.http.HttpServletResponse" %>
    <%@ page import = "java.io.IOException" %>
    %>

    <%!
        public void method() {
            System.out.println("Inside the method");
        }
    %>
    Hello out of Java method now
--%>
</body>
</html>

