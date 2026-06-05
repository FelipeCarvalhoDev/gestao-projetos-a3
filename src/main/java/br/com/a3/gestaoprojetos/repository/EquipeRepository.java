package br.com.a3.gestaoprojetos.repository;

import br.com.a3.gestaoprojetos.database.Database;
import br.com.a3.gestaoprojetos.model.Equipe;
import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.Usuario;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EquipeRepository {
    private final UsuarioRepository usuarioRepository = new UsuarioRepository();
    private final ProjetoRepository projetoRepository = new ProjetoRepository();

    public List<Equipe> listar() {
        String sql = "SELECT * FROM equipes ORDER BY nome";
        List<Equipe> equipes = new ArrayList<>();
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql);
             var resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Equipe equipe = mapear(resultSet);
                carregarMembros(equipe);
                carregarProjetos(equipe);
                equipes.add(equipe);
            }
            return equipes;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar equipes", e);
        }
    }

    public Equipe buscarPorId(int id) {
        String sql = "SELECT * FROM equipes WHERE id = ?";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (var resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return null;
                }
                Equipe equipe = mapear(resultSet);
                carregarMembros(equipe);
                carregarProjetos(equipe);
                return equipe;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao buscar equipe", e);
        }
    }

    public void salvar(Equipe equipe) {
        if (equipe.getId() == 0) {
            inserir(equipe);
        } else {
            atualizar(equipe);
        }
        salvarRelacionamentos(equipe);
    }

    public void excluir(int id) {
        String sql = "DELETE FROM equipes WHERE id = ?";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao excluir equipe", e);
        }
    }

    private void inserir(Equipe equipe) {
        String sql = "INSERT INTO equipes (nome, descricao) VALUES (?, ?)";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, equipe.getNome());
            statement.setString(2, equipe.getDescricao());
            statement.executeUpdate();
            try (var keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    equipe.setId(keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao inserir equipe", e);
        }
    }

    private void atualizar(Equipe equipe) {
        String sql = "UPDATE equipes SET nome = ?, descricao = ? WHERE id = ?";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, equipe.getNome());
            statement.setString(2, equipe.getDescricao());
            statement.setInt(3, equipe.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao atualizar equipe", e);
        }
    }

    private void salvarRelacionamentos(Equipe equipe) {
        try (var connection = Database.getConnection()) {
            connection.setAutoCommit(false);
            try (var limparMembros = connection.prepareStatement("DELETE FROM equipe_membros WHERE equipe_id = ?");
                 var limparProjetos = connection.prepareStatement("DELETE FROM equipe_projetos WHERE equipe_id = ?");
                 var inserirMembro = connection.prepareStatement("INSERT INTO equipe_membros (equipe_id, usuario_id) VALUES (?, ?)");
                 var inserirProjeto = connection.prepareStatement("INSERT INTO equipe_projetos (equipe_id, projeto_id) VALUES (?, ?)")) {
                limparMembros.setInt(1, equipe.getId());
                limparMembros.executeUpdate();
                limparProjetos.setInt(1, equipe.getId());
                limparProjetos.executeUpdate();

                for (Usuario membro : equipe.getMembros()) {
                    inserirMembro.setInt(1, equipe.getId());
                    inserirMembro.setInt(2, membro.getId());
                    inserirMembro.addBatch();
                }
                inserirMembro.executeBatch();

                for (Projeto projeto : equipe.getProjetos()) {
                    inserirProjeto.setInt(1, equipe.getId());
                    inserirProjeto.setInt(2, projeto.getId());
                    inserirProjeto.addBatch();
                }
                inserirProjeto.executeBatch();
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao salvar relacionamentos da equipe", e);
        }
    }

    private void carregarMembros(Equipe equipe) throws SQLException {
        String sql = "SELECT usuario_id FROM equipe_membros WHERE equipe_id = ?";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, equipe.getId());
            try (var resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    equipe.adicionarMembro(usuarioRepository.buscarPorId(resultSet.getInt("usuario_id")));
                }
            }
        }
    }

    private void carregarProjetos(Equipe equipe) throws SQLException {
        String sql = "SELECT projeto_id FROM equipe_projetos WHERE equipe_id = ?";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, equipe.getId());
            try (var resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    equipe.adicionarProjeto(projetoRepository.buscarPorId(resultSet.getInt("projeto_id")));
                }
            }
        }
    }

    private Equipe mapear(ResultSet resultSet) throws SQLException {
        return new Equipe(
            resultSet.getInt("id"),
            resultSet.getString("nome"),
            resultSet.getString("descricao")
        );
    }
}
