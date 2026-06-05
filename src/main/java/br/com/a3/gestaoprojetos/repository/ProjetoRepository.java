package br.com.a3.gestaoprojetos.repository;

import br.com.a3.gestaoprojetos.database.Database;
import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.StatusProjeto;
import br.com.a3.gestaoprojetos.model.Usuario;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProjetoRepository {
    private final UsuarioRepository usuarioRepository = new UsuarioRepository();

    public List<Projeto> listar() {
        String sql = "SELECT * FROM projetos ORDER BY data_termino_prevista";
        List<Projeto> projetos = new ArrayList<>();
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql);
             var resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                projetos.add(mapear(resultSet));
            }
            return projetos;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar projetos", e);
        }
    }

    public Projeto buscarPorId(int id) {
        String sql = "SELECT * FROM projetos WHERE id = ?";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (var resultSet = statement.executeQuery()) {
                return resultSet.next() ? mapear(resultSet) : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao buscar projeto", e);
        }
    }

    public void salvar(Projeto projeto) {
        if (projeto.getId() == 0) {
            inserir(projeto);
        } else {
            atualizar(projeto);
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM projetos WHERE id = ?";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao excluir projeto", e);
        }
    }

    private void inserir(Projeto projeto) {
        String sql = """
            INSERT INTO projetos (nome, descricao, data_inicio, data_termino_prevista, status, gerente_id)
            VALUES (?, ?, ?, ?, ?, ?)
            """;
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencher(statement, projeto);
            statement.executeUpdate();
            try (var keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    projeto.setId(keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao inserir projeto", e);
        }
    }

    private void atualizar(Projeto projeto) {
        String sql = """
            UPDATE projetos
            SET nome = ?, descricao = ?, data_inicio = ?, data_termino_prevista = ?, status = ?, gerente_id = ?
            WHERE id = ?
            """;
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            preencher(statement, projeto);
            statement.setInt(7, projeto.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao atualizar projeto", e);
        }
    }

    private void preencher(PreparedStatement statement, Projeto projeto) throws SQLException {
        statement.setString(1, projeto.getNome());
        statement.setString(2, projeto.getDescricao());
        statement.setString(3, projeto.getDataInicio().toString());
        statement.setString(4, projeto.getDataTerminoPrevista().toString());
        statement.setString(5, projeto.getStatus().name());
        statement.setInt(6, projeto.getGerente().getId());
    }

    private Projeto mapear(ResultSet resultSet) throws SQLException {
        Usuario gerente = usuarioRepository.buscarPorId(resultSet.getInt("gerente_id"));
        return new Projeto(
            resultSet.getInt("id"),
            resultSet.getString("nome"),
            resultSet.getString("descricao"),
            LocalDate.parse(resultSet.getString("data_inicio")),
            LocalDate.parse(resultSet.getString("data_termino_prevista")),
            StatusProjeto.valueOf(resultSet.getString("status")),
            gerente
        );
    }
}
