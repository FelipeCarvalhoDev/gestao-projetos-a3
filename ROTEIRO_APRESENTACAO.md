# Roteiro rapido de apresentacao

Formato escolhido: gravacao de tela com demonstracao do sistema funcionando, sem uso de slides.

## 1. Abertura

Este e o Sistema de Gestao de Projetos e Equipes, desenvolvido em Java para a atividade A3. O objetivo e centralizar o controle de usuarios, projetos, equipes, tarefas, prazos e relatorios.

## 2. Contexto

O projeto surgiu da necessidade de organizar melhor as informacoes de um projeto. Quando usuarios, equipes, tarefas e prazos ficam separados, o acompanhamento das entregas fica mais dificil.

Por isso, a proposta foi criar uma aplicacao simples para reunir essas informacoes em um unico sistema.

## 3. Tecnologias

O sistema foi desenvolvido em Java, com interface grafica em Swing, banco de dados SQLite, conexao JDBC, Maven e organizacao no padrao MVC.

De forma resumida:

- `model`: representa os dados principais do sistema.
- `view`: contem as telas feitas com Swing.
- `controller`: faz validacoes e coordena as acoes.
- `repository`: acessa o banco de dados SQLite.

## 4. Demonstracao pratica

Durante a gravacao, mostrar:

1. O sistema aberto no NetBeans ou ja em execucao.
2. As abas principais:
   - Usuarios
   - Projetos
   - Equipes
   - Tarefas
   - Relatorios
3. Um cadastro ou edicao simples de usuario.
4. Um projeto com gerente responsavel.
5. Uma equipe com membros e projeto vinculado.
6. Uma tarefa com prazo, status, projeto e responsavel.
7. O relatorio de desempenho.

## 5. Resultados e conclusoes

O resultado final foi uma aplicacao desktop funcional, com interface grafica e banco de dados. O sistema permite cadastrar, listar, editar e excluir usuarios, projetos, equipes e tarefas, alem de gerar relatorios de desempenho.

O projeto atende aos requisitos principais da atividade e tambem inclui diferenciais, como uso de banco de dados e interface grafica.

## 6. Fechamento

Com isso, o sistema demonstra a aplicacao de programacao orientada a objetos, MVC, CRUD, banco de dados e interface grafica. O codigo-fonte foi publicado no GitHub com instrucoes de execucao.

## Perguntas antecipadas

Possiveis perguntas:

- Por que usar Swing? Porque e uma biblioteca grafica do Java mais simples de executar no NetBeans.
- Por que usar SQLite? Porque e leve, nao exige servidor e atende bem a proposta academica.
- O sistema salva dados? Sim, os dados ficam armazenados no arquivo `gestao_projetos.db`.
- O sistema tem login? Nesta versao, o foco ficou nos cadastros, vinculos, tarefas e relatorios.
- O que poderia melhorar futuramente? Login com permissao por perfil, filtros, telas mais completas e criptografia de senha.

## Observacoes para explicar

- O projeto foi organizado usando MVC.
- As classes da pasta `model` representam os dados principais.
- As classes da pasta `controller` fazem as validacoes e chamam os repositorios.
- As classes da pasta `repository` acessam o banco SQLite.
- A interface foi feita com Swing por ser mais simples de executar no NetBeans.
