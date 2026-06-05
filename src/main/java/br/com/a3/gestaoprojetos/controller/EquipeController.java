package br.com.a3.gestaoprojetos.controller;

import br.com.a3.gestaoprojetos.model.Equipe;
import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.Usuario;
import br.com.a3.gestaoprojetos.repository.EquipeRepository;

import java.util.List;

public class EquipeController {
    private final EquipeRepository repository = new EquipeRepository();

    public List<Equipe> listar() {
        return repository.listar();
    }

    public void salvar(int id, String nome, String descricao, List<Usuario> membros, List<Projeto> projetos) {
        validar(nome, "Nome da equipe");
        validar(descricao, "Descricao");
        Equipe equipe = new Equipe(id, nome.trim(), descricao.trim());
        membros.forEach(equipe::adicionarMembro);
        projetos.forEach(equipe::adicionarProjeto);
        repository.salvar(equipe);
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
