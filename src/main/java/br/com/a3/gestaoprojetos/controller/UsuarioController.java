package br.com.a3.gestaoprojetos.controller;

import br.com.a3.gestaoprojetos.model.PerfilUsuario;
import br.com.a3.gestaoprojetos.model.Usuario;
import br.com.a3.gestaoprojetos.repository.UsuarioRepository;

import java.util.List;

public class UsuarioController {
    private final UsuarioRepository repository = new UsuarioRepository();

    public List<Usuario> listar() {
        return repository.listar();
    }

    public Usuario buscarPorId(int id) {
        return repository.buscarPorId(id);
    }

    public void salvar(int id, String nome, String cpf, String email, String cargo, String login, String senha, PerfilUsuario perfil) {
        validar(nome, "Nome completo");
        validar(cpf, "CPF");
        validar(email, "E-mail");
        validar(cargo, "Cargo");
        validar(login, "Login");
        validar(senha, "Senha");
        repository.salvar(new Usuario(id, nome.trim(), cpf.trim(), email.trim(), cargo.trim(), login.trim(), senha, perfil));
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
