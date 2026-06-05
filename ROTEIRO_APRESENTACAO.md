# Roteiro rapido de apresentacao

1. Abrir o projeto no NetBeans.
2. Executar a classe `br.com.a3.gestaoprojetos.Main`.
3. Mostrar que o sistema inicia criando o banco SQLite automaticamente.
4. Apresentar as abas principais:
   - Usuarios
   - Projetos
   - Equipes
   - Tarefas
   - Relatorios
5. Cadastrar um usuario novo.
6. Cadastrar ou editar um projeto e escolher o gerente responsavel.
7. Criar uma equipe, selecionar membros e vincular a um projeto.
8. Criar uma tarefa com prazo, projeto e responsavel.
9. Abrir a aba de relatorios e gerar o desempenho dos projetos.

## Observacoes para explicar

- O projeto foi organizado usando MVC.
- As classes da pasta `model` representam os dados principais.
- As classes da pasta `controller` fazem as validacoes e chamam os repositorios.
- As classes da pasta `repository` acessam o banco SQLite.
- A interface foi feita com Swing por ser mais simples de executar no NetBeans.
