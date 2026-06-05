package br.com.a3.gestaoprojetos.controller;

import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.StatusProjeto;
import br.com.a3.gestaoprojetos.model.Usuario;
import br.com.a3.gestaoprojetos.repository.ProjetoRepository;

import java.time.LocalDate;
import java.util.List;

public class ProjetoController {
    private final ProjetoRepository repository = new ProjetoRepository();

    public List<Projeto> listar() {
        return repository.listar();
    }

    public void salvar(int id, String nome, String descricao, LocalDate inicio, LocalDate termino, StatusProjeto status, Usuario gerente) {
        validar(nome, "Nome do projeto");
        validar(descricao, "Descricao");
        if (inicio == null || termino == null) {
            throw new IllegalArgumentException("As datas do projeto sao obrigatorias.");
        }
        if (termino.isBefore(inicio)) {
            throw new IllegalArgumentException("A data de termino nao pode ser anterior a data de inicio.");
        }
        if (gerente == null) {
            throw new IllegalArgumentException("Informe o gerente responsavel.");
        }
        repository.salvar(new Projeto(id, nome.trim(), descricao.trim(), inicio, termino, status, gerente));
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
