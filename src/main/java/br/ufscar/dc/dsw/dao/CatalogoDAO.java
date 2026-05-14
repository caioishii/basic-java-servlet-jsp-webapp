package br.ufscar.dc.dsw.dao;

import br.ufscar.dc.dsw.domain.Departamento;
import br.ufscar.dc.dsw.domain.Funcao;
import br.ufscar.dc.dsw.util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CatalogoDAO {
    public List<Funcao> listarFuncoes() {
        List<Funcao> lista = new ArrayList<>();
        String sql = "SELECT id, nome FROM funcao ORDER BY nome";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Funcao(rs.getLong("id"), rs.getString("nome")));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public List<Departamento> listarDepartamentos() {
        List<Departamento> lista = new ArrayList<>();
        String sql = "SELECT id, nome FROM departamento ORDER BY nome";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Departamento(rs.getLong("id"), rs.getString("nome")));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return lista;
    }
}
