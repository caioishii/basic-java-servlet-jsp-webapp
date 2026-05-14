<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Q3 — Lista de Strings</title></head>
<body>
    <h1>Questão 3 — Lista de Strings</h1>

    <%
        List<String> lista = (List<String>) request.getAttribute("lista");
        int menor = (Integer) request.getAttribute("menor");
    %>

    <p>Um ou mais valores são maiores que 10. Exibindo lista com
       <strong><%= menor %></strong> strings (menor dos dois valores):</p>

    <%
        for (String s : lista) {
    %>
        <p><%= s %></p>
    <%
        }
    %>

    <br>
    <a href="q3.jsp">← Novo cálculo</a>
    &nbsp;&nbsp;
    <a href="index.jsp">← Menu Principal</a>
</body>
</html>
