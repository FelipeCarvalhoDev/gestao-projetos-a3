package br.com.a3.gestaoprojetos.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DomainModelTest {
    @Test
    void equipeNaoDuplicaMembrosOuProjetos() {
        Usuario gerente = new Usuario(1, "Maria Silva", "000.000.000-00", "maria@email.com", "Gerente", "maria", "123", PerfilUsuario.GERENTE);
        Projeto projeto = new Projeto(1, "Sistema A3", "Projeto academico", LocalDate.now(), LocalDate.now().plusDays(10), StatusProjeto.PLANEJADO, gerente);
        Equipe equipe = new Equipe(1, "Equipe Desenvolvimento", "Equipe do projeto");

        equipe.adicionarMembro(gerente);
        equipe.adicionarMembro(gerente);
        equipe.adicionarProjeto(projeto);
        equipe.adicionarProjeto(projeto);

        assertEquals(1, equipe.getMembros().size());
        assertEquals(1, equipe.getProjetos().size());
        assertTrue(equipe.getMembros().contains(gerente));
        assertTrue(equipe.getProjetos().contains(projeto));
    }
}
