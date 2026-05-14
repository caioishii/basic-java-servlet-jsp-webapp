<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Q4 - Form Colaborador</title></head>
<body>
<h2>Questão 4 - <c:if test="${colaborador.id == null}">Novo</c:if><c:if test="${colaborador.id != null}">Editar</c:if> Colaborador</h2>
<c:if test="${not empty erro}"><p>${erro}</p></c:if>
<form method="post" action="q4colaboradores">
    <input type="hidden" name="id" value="${colaborador.id}">
    <p>Nome: <input type="text" name="nome" required value="${colaborador.nome}"></p>
    <p>Idade: <input type="number" name="idade" required min="18" max="130" value="${colaborador.idade}"></p>
    <p>Função:
        <select name="funcaoId" required>
            <c:forEach var="f" items="${funcoes}">
                <option value="${f.id}" <c:if test="${colaborador.funcao != null && colaborador.funcao.id == f.id}">selected</c:if>>${f.nome}</option>
            </c:forEach>
        </select>
    </p>
    <p>Departamentos:</p>
    <c:forEach var="d" items="${departamentos}">
        <label>
            <input type="checkbox" name="departamentoIds" value="${d.id}"
                <c:forEach var="sel" items="${colaborador.departamentos}">
                    <c:if test="${sel.id == d.id}">checked</c:if>
                </c:forEach>
                <c:forEach var="sel2" items="${departamentosSelecionados}">
                    <c:if test="${sel2 == d.id}">checked</c:if>
                </c:forEach>
            > ${d.nome}
        </label><br>
    </c:forEach>
    <p>
        <button type="submit">Salvar</button>
        <a href="q4colaboradores">Cancelar</a>
    </p>
</form>
</body>
</html>
