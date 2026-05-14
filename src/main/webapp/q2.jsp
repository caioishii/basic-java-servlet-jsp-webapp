<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="br.ufscar.dc.dsw.domain.Item"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Questão 2 — Item</title></head>
<body>
    <h1>Questão 2 — Cadastro de Item na Sessão</h1>

    <%
        Item item = (Item) session.getAttribute("item");
        if (item != null) {
    %>
        <div>
            <strong>Item na sessão:</strong>
            Nome: <%= item.getNome() %> | Nível: <%= item.getNivel() %>
            &nbsp;&nbsp;
            <a href="q2mostrarsessao">Ver detalhes da sessão</a>
            &nbsp;|&nbsp;
            <a href="q2encerrarsessao">Encerrar sessão</a>
        </div>
    <%
        }
    %>

    <h2>Cadastrar Item</h2>
    <form action="q2criarsessao" method="post">
        <label>Nome: <input type="text" name="nome" required></label><br><br>
        <label>Nível:
            <select name="nivel">
                <option value="alta">Alta</option>
                <option value="media">Média</option>
                <option value="baixa">Baixa</option>
            </select>
        </label><br><br>
        <button type="submit">Salvar na Sessão</button>
    </form>

    <br>
    <a href="index.jsp">← Voltar ao Menu Principal</a>
</body>
</html>
