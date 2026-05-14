<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Tabuadas</title>
</head>
<body>
    <h1>Questão 3 — Tabuadas</h1>

    <%
        int inicio = (Integer) request.getAttribute("valorInicial");
        int fim    = (Integer) request.getAttribute("valorFinal");
    %>

    <p>Exibindo tabuadas de <strong><%= inicio %></strong> a <strong><%= fim %></strong>:</p>

    <%
        for (int n = inicio; n <= fim; n++) {
    %>
        <div>
            <h3>Tabuada do <%= n %></h3>
            <%
                for (int i = 1; i <= 10; i++) {
            %>
                <p><%= n %> x <%= i %> = <%= n * i %></p>
            <%
                }
            %>
        </div>
    <%
        }
    %>

    <br><br>
    <a href="q3.jsp">← Novo cálculo</a>
    &nbsp;&nbsp;
    <a href="index.jsp">← Menu Principal</a>
</body>
</html>
