package br.com.a3.gestaoprojetos.repository;

import br.com.a3.gestaoprojetos.database.Database;
import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.StatusTarefa;
import br.com.a3.gestaoprojetos.model.Tarefa;
import br.com.a3.gestaoprojetos.model.Usuario;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TarefaRepository {
    private final ProjetoRepository projetoRepository = new ProjetoRepository();
    private final UsuarioRepository usuarioRepository = new UsuarioRepository();

    public List<Tarefa> listar() {
        String sql = "SELECT * FROM tarefas ORDER BY prazo";
        List<Tarefa> tarefas = new ArrayList<>();
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql);
             var resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                tarefas.add(mapear(resultSet));
            }
            return tarefas;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar tarefas", e);
        }
    }

    public List<Tarefa> listarPorProjeto(int projetoId) {
        String sql = "SELECT * FROM tarefas WHERE projeto_id = ? ORDER BY prazo";
        List<Tarefa> tarefas = new ArrayList<>();
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, projetoId);
            try (var resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    tarefas.add(mapear(resultSet));
                }
            }
            return tarefas;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar tarefas do projeto", e);
        }
    }

    public void salvar(Tarefa tarefa) {
        if (tarefa.getId() == 0) {
            inserir(tarefa);
        } else {
            atualizar(tarefa);
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM tarefas WHERE id = ?";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao excluir tarefa", e);
        }
    }

    private void inserir(Tarefa tarefa) {
        String sql = """
            INSERT INTO tarefas (titulo, descricao, prazo, status, projeto_id, responsavel_id)
            VALUES (?, ?, ?, ?, ?, ?)
            """;
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencher(statement, tarefa);
            statement.executeUpdate();
            try (var keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    tarefa.setId(keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao inserir tarefa", e);
        }
    }

    private void atualizar(Tarefa tarefa) {
        String sql = """
            UPDATE tarefas
            SET titulo = ?, descricao = ?, prazo = ?, status = ?, projeto_id = ?, responsavel_id = ?
            WHERE id = ?
            """;
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            preencher(statement, tarefa);
            statement.setInt(7, tarefa.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao atualizar tarefa", e);
        }
    }

    private void preencher(PreparedStatement statement, Tarefa tarefa) throws SQLException {
        statement.setString(1, tarefa.getTitulo());
        statement.setString(2, tarefa.getDescricao());
        statement.setString(3, tarefa.getPrazo().toString());
        statement.setString(4, tarefa.getStatus().name());
        statement.setInt(5, tarefa.getProjeto().getId());
        statement.setInt(6, tarefa.getResponsavel().getId());
    }

    private Tarefa mapear(ResultSet resultSet) throws SQLException {
        Projeto projeto = projetoRepository.buscarPorId(resultSet.getInt("projeto_id"));
        Usuario responsavel = usuarioRepository.buscarPorId(resultSet.getInt("responsavel_id"));
        return new Tarefa(
            resultSet.getInt("id"),
            resultSet.getString("titulo"),
            resultSet.getString("descricao"),
            LocalDate.parse(resultSet.getString("prazo")),
            StatusTarefa.valueOf(resultSet.getString("status")),
            projeto,
            responsavel
        );
    }
}
