<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Q4 - Colaboradores</title></head>
<body>
<h2>Questão 4 - CRUD Colaborador</h2>
<p><a href="q4colaboradores?acao=novo">Novo Colaborador</a> | <a href="index.jsp">Voltar ao menu</a></p>
<table border="1" cellpadding="6">
    <tr><th>ID</th><th>Nome</th><th>Idade</th><th>Função</th><th>Departamentos</th><th>Ações</th></tr>
    <c:forEach var="c" items="${colaboradores}">
        <tr>
            <td>${c.id}</td><td>${c.nome}</td><td>${c.idade}</td><td>${c.funcao.nome}</td>
            <td>
                <c:forEach var="d" items="${c.departamentos}" varStatus="st">
                    ${d.nome}<c:if test="${!st.last}">, </c:if>
                </c:forEach>
            </td>
            <td>
                <a href="q4colaboradores?acao=editar&id=${c.id}">Editar</a>
                <a href="q4colaboradores?acao=excluir&id=${c.id}" onclick="return confirm('Excluir este colaborador?');">Excluir</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
