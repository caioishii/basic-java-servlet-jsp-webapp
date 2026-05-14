<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Questão 3 — Tabuadas</title></head>
<body>
    <h1>Questão 3 — Gerador de Tabuadas</h1>

    <form action="q3calcular" method="post">
        <label>Valor inicial: <input type="number" name="valorInicial" required></label><br><br>
        <label>Valor final: &nbsp;&nbsp;<input type="number" name="valorFinal" required></label><br><br>
        <button type="submit">Gerar</button>
    </form>

    <br>
    <a href="index.jsp">← Voltar ao Menu Principal</a>
</body>
</html>
