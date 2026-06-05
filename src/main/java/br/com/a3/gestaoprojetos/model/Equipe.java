package br.com.a3.gestaoprojetos.model;

import java.util.ArrayList;
import java.util.List;

public class Equipe {
    private int id;
    private String nome;
    private String descricao;
    private final List<Usuario> membros = new ArrayList<>();
    private final List<Projeto> projetos = new ArrayList<>();

    public Equipe(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<Usuario> getMembros() {
        return membros;
    }

    public List<Projeto> getProjetos() {
        return projetos;
    }

    public void adicionarMembro(Usuario usuario) {
        if (usuario != null && membros.stream().noneMatch(m -> m.getId() == usuario.getId())) {
            membros.add(usuario);
        }
    }

    public void adicionarProjeto(Projeto projeto) {
        if (projeto != null && projetos.stream().noneMatch(p -> p.getId() == projeto.getId())) {
            projetos.add(projeto);
        }
    }

    @Override
    public String toString() {
        return nome;
    }
}
