package br.ufscar.dc.dsw.controller;

import br.ufscar.dc.dsw.dao.CatalogoDAO;
import br.ufscar.dc.dsw.dao.ColaboradorDAO;
import br.ufscar.dc.dsw.domain.Colaborador;
import br.ufscar.dc.dsw.domain.Funcao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/q4colaboradores")
public class Q4ColaboradorServlet extends HttpServlet {
    private final ColaboradorDAO colaboradorDAO = new ColaboradorDAO();
    private final CatalogoDAO catalogoDAO = new CatalogoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String acao = req.getParameter("acao");
        if (acao == null || acao.equals("listar")) {
            req.setAttribute("colaboradores", colaboradorDAO.listarTodos());
            req.getRequestDispatcher("/q4-colaborador-lista.jsp").forward(req, resp);
            return;
        }
        if (acao.equals("novo")) {
            carregarCatalogos(req);
            req.getRequestDispatcher("/q4-colaborador-form.jsp").forward(req, resp);
            return;
        }
        if (acao.equals("editar")) {
            Long id = Long.parseLong(req.getParameter("id"));
            req.setAttribute("colaborador", colaboradorDAO.buscarPorId(id));
            carregarCatalogos(req);
            req.getRequestDispatcher("/q4-colaborador-form.jsp").forward(req, resp);
            return;
        }
        if (acao.equals("excluir")) {
            Long id = Long.parseLong(req.getParameter("id"));
            colaboradorDAO.remover(id);
            resp.sendRedirect(req.getContextPath() + "/q4colaboradores");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String idStr = req.getParameter("id");
        String nome = req.getParameter("nome");
        int idade = Integer.parseInt(req.getParameter("idade"));
        Long funcaoId = Long.parseLong(req.getParameter("funcaoId"));
        String[] deps = req.getParameterValues("departamentoIds");
        List<Long> depsIds = new ArrayList<>();
        if (deps != null) for (String dep : deps) depsIds.add(Long.parseLong(dep));

        String erro = validar(nome, idade, idStr);
        if (erro != null) {
            req.setAttribute("erro", erro);
            Colaborador c = new Colaborador();
            if (idStr != null && !idStr.isBlank()) c.setId(Long.parseLong(idStr));
            c.setNome(nome);
            c.setIdade(idade);
            c.setFuncao(new Funcao(funcaoId, null));
            req.setAttribute("colaborador", c);
            req.setAttribute("departamentosSelecionados", depsIds);
            carregarCatalogos(req);
            req.getRequestDispatcher("/q4-colaborador-form.jsp").forward(req, resp);
            return;
        }

        Colaborador c = new Colaborador();
        c.setNome(nome);
        c.setIdade(idade);
        c.setFuncao(new Funcao(funcaoId, null));

        if (idStr == null || idStr.isBlank()) {
            colaboradorDAO.inserir(c, depsIds);
        } else {
            c.setId(Long.parseLong(idStr));
            colaboradorDAO.atualizar(c, depsIds);
        }
        resp.sendRedirect(req.getContextPath() + "/q4colaboradores");
    }

    private String validar(String nome, int idade, String idStr) {
        if (nome == null || nome.isBlank()) return "Nome é obrigatório.";
        if (idade < 18 || idade > 130) return "Idade deve estar entre 18 e 130.";
        Long idIgnorar = (idStr == null || idStr.isBlank()) ? null : Long.parseLong(idStr);
        if (colaboradorDAO.existeNome(nome, idIgnorar)) return "Nome não pode ser repetido.";
        return null;
    }

    private void carregarCatalogos(HttpServletRequest req) {
        req.setAttribute("funcoes", catalogoDAO.listarFuncoes());
        req.setAttribute("departamentos", catalogoDAO.listarDepartamentos());
    }
}
