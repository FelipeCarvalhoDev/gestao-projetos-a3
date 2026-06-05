# Sistema de Gestao de Projetos e Equipes

Projeto A3 desenvolvido em Java para gerenciar usuarios, projetos, equipes, tarefas, prazos e relatorios de desempenho.

## Tecnologias

- Java 17
- Swing
- SQLite
- JDBC
- Maven
- Padrao MVC

## Como executar no NetBeans

1. Instale o JDK 17 ou superior.
2. Abra o NetBeans.
3. Clique em `File > Open Project`.
4. Selecione a pasta deste projeto.
5. Aguarde o NetBeans baixar as dependencias do Maven.
6. Execute a classe `br.com.a3.gestaoprojetos.Main`.

Tambem e possivel executar pelo terminal com:

```bash
mvn clean test
mvn exec:java
```

## Funcionalidades

- Cadastro, listagem, edicao e exclusao de usuarios.
- Cadastro, listagem, edicao e exclusao de projetos.
- Cadastro, listagem, edicao e exclusao de equipes.
- Vinculo de membros em equipes.
- Vinculo de equipes em projetos.
- Cadastro, listagem, edicao e exclusao de tarefas.
- Relatorio de desempenho por projeto.

## Dados iniciais

Ao iniciar pela primeira vez, o sistema cria um banco SQLite chamado `gestao_projetos.db` e insere dados de exemplo para facilitar testes e apresentacao.
