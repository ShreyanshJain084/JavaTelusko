<%@page language="java" %>

<%--
<html>
<body>
   <h2>Hello World!!!!</h2>
</body>
</html>
--%>

<%-- Sending data to the controller: --%>
<%--<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    </body>
        <%--<h2>Result is: </h2>--%>

        <%--<h2>Result is: <%=session.getAttribute("result")%></h2>--%>  <%--THIS IS ONE WAY--%>
        <h2>Result is: ${result}</h2>   <%--THIS IS THE SECOND WAY USING JSTL WHICH JSP STANDARD LIBRARY WHCIH ALLOWS YOU TO DIRECTLY USE CERTAIN TAGS--%>


    </body>
</html>

<%--<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    </body>
        <%--<h2>Result is: </h2>--%>

        <%--<h2>Result is: <%=session.getAttribute("result")%></h2>--%>  <%--THIS IS ONE WAY--%>
        <%--<h2>Welcome to Shreyansh Academy</h2>--%>
        <%--<p>${alien}<p>--%>   <%--THIS IS THE SECOND WAY USING JSTL (JSP STANDARD LIBRARY) WHICH ALLOWS YOU TO DIRECTLY USE CERTAIN TAGS--%>

    </body>
</html>
<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    </body>
        <%--<h2>Result is: </h2>--%>

        <%--<h2>Result is: <%=session.getAttribute("result")%></h2>--%>  <%--THIS IS ONE WAY--%>
        <h2>Welcome to Shreyansh Academy</h2>
        <p>${alien}<p>   <%--THIS IS THE SECOND WAY USING JSTL (JSP STANDARD LIBRARY) WHICH ALLOWS YOU TO DIRECTLY USE CERTAIN TAGS--%>
        <p>Welcome to the ${course} world<p>


    </body>
</html>