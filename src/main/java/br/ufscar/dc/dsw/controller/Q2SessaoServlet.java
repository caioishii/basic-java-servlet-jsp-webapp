package br.ufscar.dc.dsw.controller;

import br.ufscar.dc.dsw.domain.Item;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

@WebServlet({"/q2mostrarsessao", "/q2encerrarsessao"})
public class Q2SessaoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String rota = request.getServletPath();

        if ("/q2encerrarsessao".equals(rota)) {
            encerrarSessao(request, response);
        } else {
            mostrarSessao(request, response);
        }
    }

    private void mostrarSessao(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
        out.println("<title>Q2 — Dados da Sessão</title></head><body>");
        out.println("<h1>Questão 2 — Dados da Sessão HTTP</h1>");

        if (session == null) {
            out.println("<p><strong>Nenhuma sessão ativa.</strong></p>");
            out.println("<p><a href='q2.jsp'>Criar sessão</a></p>");
        } else {
            out.println("<table border='1' cellpadding='8' cellspacing='0'>");
            out.println("<tr><th>Atributo</th><th>Valor</th></tr>");
            out.println("<tr><td>ID da Sessão</td><td>" + session.getId() + "</td></tr>");
            out.println("<tr><td>Último Acesso</td><td>" +
                    new Date(session.getLastAccessedTime()) + "</td></tr>");

            Item item = (Item) session.getAttribute("item");
            if (item != null) {
                out.println("<tr><td>Item — Nome</td><td>" + item.getNome() + "</td></tr>");
                out.println("<tr><td>Item — Nível</td><td>" + item.getNivel() + "</td></tr>");
            } else {
                out.println("<tr><td>Item</td><td><em>Nenhum item na sessão</em></td></tr>");
            }
            out.println("</table>");
            out.println("<br><a href='q2encerrarsessao'>Encerrar sessão</a>");
        }

        out.println("<br><br><a href='q2.jsp'>← Voltar ao formulário</a>");
        out.println("&nbsp;&nbsp;<a href='index.jsp'>← Menu Principal</a>");
        out.println("</body></html>");
    }

    private void encerrarSessao(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
        out.println("<title>Q2 — Sessão Encerrada</title></head><body>");
        out.println("<h1>Sessão encerrada com sucesso.</h1>");
        out.println("<p>A sessão foi invalidada.</p>");
        out.println("<a href='q2.jsp'>← Voltar ao formulário</a>");
        out.println("&nbsp;&nbsp;<a href='index.jsp'>← Menu Principal</a>");
        out.println("</body></html>");
    }
}
