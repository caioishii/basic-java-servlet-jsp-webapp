<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Prova DSW1 - Menu Principal</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        h1 { color: #333; }
        h2 { color: #555; margin-top: 28px; }
        ul { line-height: 2.2; }
        a { color: #0066cc; }
    </style>
</head>
<body>
    <h1>Prova DSW1 - Menu Principal</h1>

    <h2>Questao 1 - Redirect por parametro "alvo"</h2>
    <ul>
        <li><a href="questao1?alvo=page1">Q1 - alvo=page1</a></li>
        <li><a href="questao1?alvo=page2">Q1 - alvo=page2</a></li>
        <li><a href="questao1?alvo=page3">Q1 - alvo=page3</a></li>
        <li><a href="questao1?alvo=default">Q1 - alvo=default</a></li>
        <li><a href="questao1?alvo=invalido">Q1 - alvo invalido (deve ir para default.jsp)</a></li>
        <li><a href="questao1">Q1 - sem parametro (deve ir para default.jsp)</a></li>
    </ul>

    <h2>Questao 2 - Sessao com objeto Item</h2>
    <ul>
        <li><a href="q2.jsp">Q2 - Formulario de Item</a></li>
        <li><a href="q2mostrarsessao">Q2 - Mostrar sessao</a></li>
        <li><a href="q2encerrarsessao">Q2 - Encerrar sessao</a></li>
    </ul>

    <h2>Questao 3 - Tabuadas</h2>
    <ul>
        <li><a href="q3.jsp">Q3 - Formulario de intervalo</a></li>
    </ul>
    <h2>Questao 4 - CRUD Colaborador (MVC + JDBC)</h2>
    <ul>
        <li><a href="q4colaboradores">Q4 - Listar colaboradores</a></li>
    </ul>
</body>
</html>
