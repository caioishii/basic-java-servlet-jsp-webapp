package br.ufscar.dc.dsw.controller;

import br.ufscar.dc.dsw.domain.Item;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/q2criarsessao")
public class Q2CriarSessaoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nome  = request.getParameter("nome");
        String nivel = request.getParameter("nivel");

        Item item = new Item(nome, nivel);

        HttpSession session = request.getSession();
        session.setAttribute("item", item);

        response.sendRedirect(request.getContextPath() + "/q2.jsp");
    }
}
