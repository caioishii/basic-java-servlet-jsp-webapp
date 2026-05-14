<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Q3 — Erro</title></head>
<body>
    <h1>Questão 3 — Erro de Validação</h1>

    <div>
        <strong>Erro:</strong> <%= request.getAttribute("erro") %>
    </div>

    <br>
    <a href="q3.jsp">← Tentar novamente</a>
    &nbsp;&nbsp;
    <a href="index.jsp">← Menu Principal</a>
</body>
</html>
