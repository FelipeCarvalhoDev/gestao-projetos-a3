# Roteiro rapido de apresentacao

## 1. Estrutura clara

Inicio: apresentar o problema e o objetivo do sistema.

Meio: explicar rapidamente as tecnologias e mostrar a demonstracao pratica.

Final: concluir com os resultados, aprendizados e link do GitHub.

## 2. Contextualizacao

O projeto surgiu da necessidade de organizar melhor projetos, equipes, tarefas, prazos e responsaveis. Em muitos trabalhos, essas informacoes ficam espalhadas, o que dificulta o acompanhamento das entregas e a divisao de responsabilidades.

A proposta foi desenvolver um sistema simples, em Java, para centralizar esses dados e facilitar a gestao dos projetos.

## 3. Desenvolvimento

O sistema foi desenvolvido usando Java, Swing, SQLite, JDBC, Maven e o padrao MVC.

O MVC foi usado para separar as responsabilidades:

- `model`: representa os dados principais do sistema.
- `view`: contem as telas feitas com Swing.
- `controller`: faz validacoes e coordena as acoes.
- `repository`: acessa o banco de dados SQLite.

## 4. Demonstracao pratica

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

## 5. Resultados e conclusoes

O resultado final foi uma aplicacao desktop funcional, com interface grafica e banco de dados. O sistema permite cadastrar, listar, editar e excluir usuarios, projetos, equipes e tarefas, alem de gerar um relatorio de desempenho por projeto.

O projeto atende aos requisitos principais da atividade e tambem inclui diferenciais, como uso de banco de dados e interface grafica.

## 6. Contribuicao individual

Como o trabalho foi desenvolvido individualmente, todas as etapas ficaram sob minha responsabilidade: levantamento dos requisitos, planejamento, desenvolvimento, testes, documentacao e publicacao no GitHub.

## 7. Perguntas antecipadas

Possiveis perguntas:

- Por que usar Swing? Porque e uma biblioteca grafica do Java mais simples de executar no NetBeans.
- Por que usar SQLite? Porque e leve, nao exige servidor e atende bem a proposta academica.
- O sistema salva dados? Sim, os dados ficam armazenados no arquivo `gestao_projetos.db`.
- O sistema tem login? Nesta versao, o foco ficou nos cadastros, vinculos, tarefas e relatorios.
- O que poderia melhorar futuramente? Login com permissao por perfil, filtros, telas mais completas e criptografia de senha.

## 8. Apresentacao visual

Sugestao de slides:

1. Titulo do projeto.
2. Problema identificado.
3. Objetivo da solucao.
4. Tecnologias utilizadas.
5. Arquitetura MVC.
6. Prints ou demonstracao do sistema.
7. Resultados e aprendizados.
8. Link do GitHub.

## Observacoes para explicar

- O projeto foi organizado usando MVC.
- As classes da pasta `model` representam os dados principais.
- As classes da pasta `controller` fazem as validacoes e chamam os repositorios.
- As classes da pasta `repository` acessam o banco SQLite.
- A interface foi feita com Swing por ser mais simples de executar no NetBeans.
