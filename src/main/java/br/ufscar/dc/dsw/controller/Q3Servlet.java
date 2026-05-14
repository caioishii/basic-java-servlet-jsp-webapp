package br.ufscar.dc.dsw.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/q3calcular")
public class Q3Servlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        int valorInicial = Integer.parseInt(request.getParameter("valorInicial"));
        int valorFinal = Integer.parseInt(request.getParameter("valorFinal"));

        RequestDispatcher rd;

        if (valorInicial < 0 || valorFinal < 0) {
            String msg;
            if (valorInicial < 0 && valorFinal < 0) {
                msg = "Ambos os valores sao negativos. Informe apenas valores inteiros nao-negativos.";
            } else if (valorInicial < 0) {
                msg = "O valor inicial (" + valorInicial + ") e negativo. Informe um valor nao-negativo.";
            } else {
                msg = "O valor final (" + valorFinal + ") e negativo. Informe um valor nao-negativo.";
            }
            request.setAttribute("erro", msg);
            rd = request.getRequestDispatcher("/q3erro.jsp");
            rd.forward(request, response);
            return;
        }

        if (valorInicial > valorFinal) {
            String msg = "O valor inicial (" + valorInicial + ") e maior que o valor final ("
                    + valorFinal + "). O intervalo deve ser crescente.";
            request.setAttribute("erro", msg);
            rd = request.getRequestDispatcher("/q3erro.jsp");
            rd.forward(request, response);
            return;
        }

        if (valorInicial > 10 || valorFinal > 10) {
            int menor = Math.min(valorInicial, valorFinal);
            List<String> lista = new ArrayList<>();
            for (int i = 1; i <= menor; i++) {
                lista.add("String numero " + i + " (de " + menor + " no total)");
            }
            request.setAttribute("lista", lista);
            request.setAttribute("menor", menor);
            rd = request.getRequestDispatcher("/q3strings.jsp");
            rd.forward(request, response);
            return;
        }

        request.setAttribute("valorInicial", valorInicial);
        request.setAttribute("valorFinal", valorFinal);
        rd = request.getRequestDispatcher("/q3tabuadas.jsp");
        rd.forward(request, response);
    }
}
