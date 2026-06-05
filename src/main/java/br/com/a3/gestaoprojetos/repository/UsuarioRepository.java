package br.com.a3.gestaoprojetos.repository;

import br.com.a3.gestaoprojetos.database.Database;
import br.com.a3.gestaoprojetos.model.PerfilUsuario;
import br.com.a3.gestaoprojetos.model.Usuario;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    public List<Usuario> listar() {
        String sql = "SELECT * FROM usuarios ORDER BY nome_completo";
        List<Usuario> usuarios = new ArrayList<>();
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql);
             var resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                usuarios.add(mapear(resultSet));
            }
            return usuarios;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar usuarios", e);
        }
    }

    public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (var resultSet = statement.executeQuery()) {
                return resultSet.next() ? mapear(resultSet) : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao buscar usuario", e);
        }
    }

    public void salvar(Usuario usuario) {
        if (usuario.getId() == 0) {
            inserir(usuario);
        } else {
            atualizar(usuario);
        }
    }

    public void excluir(int id) {
        try (var connection = Database.getConnection()) {
            connection.setAutoCommit(false);
            try (var limparMembros = connection.prepareStatement("DELETE FROM equipe_membros WHERE usuario_id = ?");
                 var limparTarefas = connection.prepareStatement("DELETE FROM tarefas WHERE responsavel_id = ?");
                 var excluir = connection.prepareStatement("DELETE FROM usuarios WHERE id = ?")) {
                limparMembros.setInt(1, id);
                limparMembros.executeUpdate();
                limparTarefas.setInt(1, id);
                limparTarefas.executeUpdate();
                excluir.setInt(1, id);
                excluir.executeUpdate();
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao excluir usuario. Verifique se ele e gerente de algum projeto.", e);
        }
    }

    private void inserir(Usuario usuario) {
        String sql = """
            INSERT INTO usuarios (nome_completo, cpf, email, cargo, login, senha, perfil)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencher(statement, usuario);
            statement.executeUpdate();
            try (var keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    usuario.setId(keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao inserir usuario", e);
        }
    }

    private void atualizar(Usuario usuario) {
        String sql = """
            UPDATE usuarios
            SET nome_completo = ?, cpf = ?, email = ?, cargo = ?, login = ?, senha = ?, perfil = ?
            WHERE id = ?
            """;
        try (var connection = Database.getConnection();
             var statement = connection.prepareStatement(sql)) {
            preencher(statement, usuario);
            statement.setInt(8, usuario.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao atualizar usuario", e);
        }
    }

    private void preencher(PreparedStatement statement, Usuario usuario) throws SQLException {
        statement.setString(1, usuario.getNomeCompleto());
        statement.setString(2, usuario.getCpf());
        statement.setString(3, usuario.getEmail());
        statement.setString(4, usuario.getCargo());
        statement.setString(5, usuario.getLogin());
        statement.setString(6, usuario.getSenha());
        statement.setString(7, usuario.getPerfil().name());
    }

    private Usuario mapear(ResultSet resultSet) throws SQLException {
        return new Usuario(
            resultSet.getInt("id"),
            resultSet.getString("nome_completo"),
            resultSet.getString("cpf"),
            resultSet.getString("email"),
            resultSet.getString("cargo"),
            resultSet.getString("login"),
            resultSet.getString("senha"),
            PerfilUsuario.valueOf(resultSet.getString("perfil"))
        );
    }
}
