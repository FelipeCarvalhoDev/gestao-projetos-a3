package br.com.a3.gestaoprojetos.controller;

import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.StatusTarefa;
import br.com.a3.gestaoprojetos.model.Tarefa;
import br.com.a3.gestaoprojetos.model.Usuario;
import br.com.a3.gestaoprojetos.repository.TarefaRepository;

import java.time.LocalDate;
import java.util.List;

public class TarefaController {
    private final TarefaRepository repository = new TarefaRepository();

    public List<Tarefa> listar() {
        return repository.listar();
    }

    public void salvar(int id, String titulo, String descricao, LocalDate prazo, StatusTarefa status, Projeto projeto, Usuario responsavel) {
        validar(titulo, "Titulo");
        validar(descricao, "Descricao");
        if (prazo == null) {
            throw new IllegalArgumentException("Prazo e obrigatorio.");
        }
        if (projeto == null) {
            throw new IllegalArgumentException("Informe o projeto.");
        }
        if (responsavel == null) {
            throw new IllegalArgumentException("Informe o responsavel.");
        }
        repository.salvar(new Tarefa(id, titulo.trim(), descricao.trim(), prazo, status, projeto, responsavel));
    }

    public void excluir(int id) {
        repository.excluir(id);
    }

    private void validar(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " e obrigatorio.");
        }
    }
}
