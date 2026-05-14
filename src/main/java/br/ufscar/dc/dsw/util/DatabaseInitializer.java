package br.ufscar.dc.dsw.util;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@WebListener
public class DatabaseInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try (Connection conn = ConnectionFactory.getConnection()) {
            if (tabelaExiste(conn, "FUNCAO")) {
                return;
            }

            String script = carregarScript();
            List<String> comandos = separarComandos(script);
            try (Statement st = conn.createStatement()) {
                for (String sql : comandos) {
                    if (!sql.isBlank()) {
                        st.execute(sql);
                    }
                }
            }
        } catch (Exception e) {
            sce.getServletContext().log("Falha ao inicializar banco com schema-q4.sql", e);
        }
    }

    private boolean tabelaExiste(Connection conn, String nomeTabela) throws Exception {
        DatabaseMetaData meta = conn.getMetaData();
        String upper = nomeTabela.toUpperCase();
        String lower = nomeTabela.toLowerCase();
        try (var rs = meta.getTables(null, null, upper, new String[]{"TABLE"})) {
            if (rs.next()) return true;
        }
        try (var rs = meta.getTables(null, null, lower, new String[]{"TABLE"})) {
            if (rs.next()) return true;
        }
        try (var rs = meta.getTables(null, null, nomeTabela, new String[]{"TABLE"})) {
            if (rs.next()) return true;
        }
        return false;
            }

    private String carregarScript() throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("schema-q4.sql");
        if (is == null) {
            throw new IllegalStateException("Arquivo schema-q4.sql não encontrado no classpath.");
        }
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                sb.append(linha).append('\n');
            }
        }
        return sb.toString();
    }

    private List<String> separarComandos(String script) {
        List<String> comandos = new ArrayList<>();
        StringBuilder atual = new StringBuilder();
        for (String linha : script.split("\\R")) {
            String trim = linha.trim();
            if (trim.startsWith("--") || trim.isEmpty()) {
                continue;
            }
            atual.append(linha).append('\n');
            if (trim.endsWith(";")) {
                String sql = atual.toString().trim();
                comandos.add(sql.substring(0, sql.length() - 1));
                atual.setLength(0);
            }
        }
        if (!atual.toString().trim().isEmpty()) {
            comandos.add(atual.toString().trim());
        }
        return comandos;
    }
}
