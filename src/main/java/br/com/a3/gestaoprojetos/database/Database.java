package br.com.a3.gestaoprojetos.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static final String URL = "jdbc:sqlite:gestao_projetos.db";

    private Database() {
    }

    public static Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(URL);
        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }
        return connection;
    }

    public static void initialize() {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
            criarTabelas(statement);
            popularDadosIniciais(statement);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao inicializar banco de dados", e);
        }
    }

    private static void criarTabelas(Statement statement) throws SQLException {
        statement.execute("""
            CREATE TABLE IF NOT EXISTS usuarios (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome_completo TEXT NOT NULL,
                cpf TEXT NOT NULL,
                email TEXT NOT NULL,
                cargo TEXT NOT NULL,
                login TEXT NOT NULL UNIQUE,
                senha TEXT NOT NULL,
                perfil TEXT NOT NULL
            )
            """);

        statement.execute("""
            CREATE TABLE IF NOT EXISTS projetos (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                descricao TEXT NOT NULL,
                data_inicio TEXT NOT NULL,
                data_termino_prevista TEXT NOT NULL,
                status TEXT NOT NULL,
                gerente_id INTEGER NOT NULL,
                FOREIGN KEY (gerente_id) REFERENCES usuarios(id)
            )
            """);

        statement.execute("""
            CREATE TABLE IF NOT EXISTS equipes (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                descricao TEXT NOT NULL
            )
            """);

        statement.execute("""
            CREATE TABLE IF NOT EXISTS equipe_membros (
                equipe_id INTEGER NOT NULL,
                usuario_id INTEGER NOT NULL,
                PRIMARY KEY (equipe_id, usuario_id),
                FOREIGN KEY (equipe_id) REFERENCES equipes(id) ON DELETE CASCADE,
                FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
            )
            """);

        statement.execute("""
            CREATE TABLE IF NOT EXISTS equipe_projetos (
                equipe_id INTEGER NOT NULL,
                projeto_id INTEGER NOT NULL,
                PRIMARY KEY (equipe_id, projeto_id),
                FOREIGN KEY (equipe_id) REFERENCES equipes(id) ON DELETE CASCADE,
                FOREIGN KEY (projeto_id) REFERENCES projetos(id) ON DELETE CASCADE
            )
            """);

        statement.execute("""
            CREATE TABLE IF NOT EXISTS tarefas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                titulo TEXT NOT NULL,
                descricao TEXT NOT NULL,
                prazo TEXT NOT NULL,
                status TEXT NOT NULL,
                projeto_id INTEGER NOT NULL,
                responsavel_id INTEGER NOT NULL,
                FOREIGN KEY (projeto_id) REFERENCES projetos(id) ON DELETE CASCADE,
                FOREIGN KEY (responsavel_id) REFERENCES usuarios(id)
            )
            """);
    }

    private static void popularDadosIniciais(Statement statement) throws SQLException {
        // Dados iniciais para a apresentacao e para testar sem precisar cadastrar tudo do zero.
        var resultSet = statement.executeQuery("SELECT COUNT(*) AS total FROM usuarios");
        if (resultSet.next() && resultSet.getInt("total") > 0) {
            return;
        }

        statement.executeUpdate("""
            INSERT INTO usuarios (nome_completo, cpf, email, cargo, login, senha, perfil) VALUES
            ('Administrador do Sistema', '000.000.000-01', 'admin@a3.com', 'Administrador', 'admin', 'admin123', 'ADMINISTRADOR'),
            ('Camila Rocha', '000.000.000-02', 'camila@a3.com', 'Gerente de Projetos', 'camila', '123', 'GERENTE'),
            ('Joao Santos', '000.000.000-03', 'joao@a3.com', 'Desenvolvedor', 'joao', '123', 'COLABORADOR')
            """);

        statement.executeUpdate("""
            INSERT INTO projetos (nome, descricao, data_inicio, data_termino_prevista, status, gerente_id) VALUES
            ('Sistema de Gestao A3', 'Sistema para gestao de projetos, equipes e tarefas.', '2026-06-03', '2026-06-05', 'EM_ANDAMENTO', 2)
            """);

        statement.executeUpdate("""
            INSERT INTO equipes (nome, descricao) VALUES
            ('Equipe Desenvolvimento', 'Equipe responsavel pela implementacao do sistema.')
            """);

        statement.executeUpdate("INSERT INTO equipe_membros (equipe_id, usuario_id) VALUES (1, 2), (1, 3)");
        statement.executeUpdate("INSERT INTO equipe_projetos (equipe_id, projeto_id) VALUES (1, 1)");

        statement.executeUpdate("""
            INSERT INTO tarefas (titulo, descricao, prazo, status, projeto_id, responsavel_id) VALUES
            ('Criar estrutura MVC', 'Organizar o projeto em model, view e controller.', '2026-06-03', 'CONCLUIDA', 1, 3),
            ('Implementar banco de dados', 'Criar tabelas e persistencia com SQLite.', '2026-06-04', 'EM_ANDAMENTO', 1, 3),
            ('Preparar entrega', 'Testar o sistema e escrever instrucoes no README.', '2026-06-05', 'PENDENTE', 1, 2)
            """);
    }
}
