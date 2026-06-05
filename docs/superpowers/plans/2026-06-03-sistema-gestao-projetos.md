# Sistema de Gestao de Projetos Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a Java desktop system for managing users, projects, teams, tasks, deadlines, and project performance reports.

**Architecture:** The application follows MVC. Models represent the domain, repositories isolate database access, controllers coordinate business actions, and Swing views handle user interaction.

**Tech Stack:** Java, Swing, Maven, SQLite, JDBC, JUnit.

---

### Task 1: Project Skeleton

**Files:**
- Create: `pom.xml`
- Create: `README.md`
- Create: `src/main/java/br/com/a3/gestaoprojetos/Main.java`
- Create: `src/test/java/br/com/a3/gestaoprojetos/model/DomainModelTest.java`

- [ ] Create a Maven project compatible with NetBeans.
- [ ] Add SQLite JDBC and JUnit dependencies.
- [ ] Add the main entry point.
- [ ] Add the first model test.

### Task 2: Domain Models

**Files:**
- Create: `src/main/java/br/com/a3/gestaoprojetos/model/PerfilUsuario.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/model/StatusProjeto.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/model/StatusTarefa.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/model/Usuario.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/model/Projeto.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/model/Equipe.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/model/Tarefa.java`

- [ ] Model users with name, CPF, email, role, login, password, and profile.
- [ ] Model projects with description, dates, status, and responsible manager.
- [ ] Model teams with members and support for multiple projects.
- [ ] Model tasks with responsible user, due date, and status.

### Task 3: Database Layer

**Files:**
- Create: `src/main/java/br/com/a3/gestaoprojetos/database/Database.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/repository/UsuarioRepository.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/repository/ProjetoRepository.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/repository/EquipeRepository.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/repository/TarefaRepository.java`

- [ ] Create SQLite tables on startup.
- [ ] Implement CRUD for users, projects, teams, and tasks.
- [ ] Store team members and project-team links in relationship tables.

### Task 4: Controllers

**Files:**
- Create: `src/main/java/br/com/a3/gestaoprojetos/controller/UsuarioController.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/controller/ProjetoController.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/controller/EquipeController.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/controller/TarefaController.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/controller/RelatorioController.java`

- [ ] Validate required fields.
- [ ] Coordinate repository operations.
- [ ] Generate project performance summaries.

### Task 5: Swing Interface

**Files:**
- Create: `src/main/java/br/com/a3/gestaoprojetos/view/MainFrame.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/view/UsuariosPanel.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/view/ProjetosPanel.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/view/EquipesPanel.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/view/TarefasPanel.java`
- Create: `src/main/java/br/com/a3/gestaoprojetos/view/RelatoriosPanel.java`

- [ ] Create tabs for each system area.
- [ ] Provide create, list, update, and delete actions.
- [ ] Provide a report view for project progress.

### Task 6: Finalization

**Files:**
- Modify: `README.md`

- [ ] Add instructions to run in NetBeans.
- [ ] Add default sample data.
- [ ] Run build and tests.
- [ ] Prepare GitHub delivery.
