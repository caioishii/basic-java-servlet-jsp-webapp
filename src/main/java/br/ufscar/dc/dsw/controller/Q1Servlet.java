package br.ufscar.dc.dsw.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/questao1")
public class Q1Servlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String alvo = request.getParameter("alvo");
        String destino;

        if ("page1".equals(alvo)) {
            destino = "/page1.jsp";
        } else if ("page2".equals(alvo)) {
            destino = "/page2.jsp";
        } else if ("page3".equals(alvo)) {
            destino = "/page3.jsp";
        } else if ("default".equals(alvo)) {
            destino = "/default.jsp";
        } else {
            destino = "/default.jsp";
        }

        response.sendRedirect(request.getContextPath() + destino);
    }
}
