package br.ufscar.dc.dsw.dao;

import br.ufscar.dc.dsw.domain.Colaborador;
import br.ufscar.dc.dsw.domain.Departamento;
import br.ufscar.dc.dsw.domain.Funcao;
import br.ufscar.dc.dsw.util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ColaboradorDAO {
    public List<Colaborador> listarTodos() {
        Map<Long, Colaborador> map = new HashMap<>();
        String sql = "SELECT c.id AS c_id, c.nome AS c_nome, c.idade, f.id AS f_id, f.nome AS f_nome, d.id AS d_id, d.nome AS d_nome " +
                "FROM colaborador c JOIN funcao f ON c.funcao_id = f.id " +
                "LEFT JOIN colaborador_departamento cd ON c.id = cd.colaborador_id " +
                "LEFT JOIN departamento d ON cd.departamento_id = d.id ORDER BY c.nome";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Long cid = rs.getLong("c_id");
                Colaborador c = map.get(cid);
                if (c == null) {
                    c = new Colaborador();
                    c.setId(cid);
                    c.setNome(rs.getString("c_nome"));
                    c.setIdade(rs.getInt("idade"));
                    c.setFuncao(new Funcao(rs.getLong("f_id"), rs.getString("f_nome")));
                    map.put(cid, c);
                }
                Long did = rs.getLong("d_id");
                if (!rs.wasNull()) {
                    c.getDepartamentos().add(new Departamento(did, rs.getString("d_nome")));
                }
            }
            return new ArrayList<>(map.values());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Colaborador buscarPorId(Long id) {
        String sql = "SELECT c.id AS c_id, c.nome AS c_nome, c.idade, f.id AS f_id, f.nome AS f_nome, d.id AS d_id, d.nome AS d_nome " +
                "FROM colaborador c JOIN funcao f ON c.funcao_id = f.id " +
                "LEFT JOIN colaborador_departamento cd ON c.id = cd.colaborador_id " +
                "LEFT JOIN departamento d ON cd.departamento_id = d.id WHERE c.id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                Colaborador c = null;
                while (rs.next()) {
                    if (c == null) {
                        c = new Colaborador();
                        c.setId(rs.getLong("c_id"));
                        c.setNome(rs.getString("c_nome"));
                        c.setIdade(rs.getInt("idade"));
                        c.setFuncao(new Funcao(rs.getLong("f_id"), rs.getString("f_nome")));
                    }
                    Long did = rs.getLong("d_id");
                    if (!rs.wasNull()) c.getDepartamentos().add(new Departamento(did, rs.getString("d_nome")));
                }
                return c;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean existeNome(String nome, Long idIgnorar) {
        String sql = "SELECT COUNT(*) FROM colaborador WHERE nome = ? AND (? IS NULL OR id <> ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            if (idIgnorar == null) {
                ps.setNull(2, java.sql.Types.BIGINT);
                ps.setNull(3, java.sql.Types.BIGINT);
            } else {
                ps.setLong(2, idIgnorar);
                ps.setLong(3, idIgnorar);
            }
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void inserir(Colaborador c, List<Long> departamentosIds) {
        String sqlColab = "INSERT INTO colaborador (nome, idade, funcao_id) VALUES (?, ?, ?)";
        String sqlDep = "INSERT INTO colaborador_departamento (colaborador_id, departamento_id) VALUES (?, ?)";
        try (Connection conn = ConnectionFactory.getConnection()) {
            conn.setAutoCommit(false);
            Long novoId;
            try (PreparedStatement ps = conn.prepareStatement(sqlColab, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, c.getNome());
                ps.setInt(2, c.getIdade());
                ps.setLong(3, c.getFuncao().getId());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    novoId = rs.getLong(1);
                }
            }
            if (departamentosIds != null) {
                try (PreparedStatement psDep = conn.prepareStatement(sqlDep)) {
                    for (Long depId : departamentosIds) {
                        psDep.setLong(1, novoId);
                        psDep.setLong(2, depId);
                        psDep.addBatch();
                    }
                    psDep.executeBatch();
                }
            }
            conn.commit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void atualizar(Colaborador c, List<Long> departamentosIds) {
        String sqlColab = "UPDATE colaborador SET nome = ?, idade = ?, funcao_id = ? WHERE id = ?";
        String sqlDeleteDep = "DELETE FROM colaborador_departamento WHERE colaborador_id = ?";
        String sqlInsertDep = "INSERT INTO colaborador_departamento (colaborador_id, departamento_id) VALUES (?, ?)";
        try (Connection conn = ConnectionFactory.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sqlColab)) {
                ps.setString(1, c.getNome());
                ps.setInt(2, c.getIdade());
                ps.setLong(3, c.getFuncao().getId());
                ps.setLong(4, c.getId());
                ps.executeUpdate();
            }
            try (PreparedStatement ps = conn.prepareStatement(sqlDeleteDep)) {
                ps.setLong(1, c.getId());
                ps.executeUpdate();
            }
            if (departamentosIds != null) {
                try (PreparedStatement ps = conn.prepareStatement(sqlInsertDep)) {
                    for (Long depId : departamentosIds) {
                        ps.setLong(1, c.getId());
                        ps.setLong(2, depId);
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
            }
            conn.commit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void remover(Long id) {
        String sql = "DELETE FROM colaborador WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
