package br.com.a3.gestaoprojetos.controller;

import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.StatusTarefa;
import br.com.a3.gestaoprojetos.model.Tarefa;
import br.com.a3.gestaoprojetos.repository.ProjetoRepository;
import br.com.a3.gestaoprojetos.repository.TarefaRepository;

import java.time.LocalDate;
import java.util.List;

public class RelatorioController {
    private final ProjetoRepository projetoRepository = new ProjetoRepository();
    private final TarefaRepository tarefaRepository = new TarefaRepository();

    public String gerarRelatorio() {
        StringBuilder relatorio = new StringBuilder();
        for (Projeto projeto : projetoRepository.listar()) {
            List<Tarefa> tarefas = tarefaRepository.listarPorProjeto(projeto.getId());
            long total = tarefas.size();
            long concluidas = tarefas.stream().filter(t -> t.getStatus() == StatusTarefa.CONCLUIDA).count();
            // Considera atrasada quando o prazo passou e a tarefa ainda nao foi concluida.
            long atrasadas = tarefas.stream()
                .filter(t -> t.getStatus() != StatusTarefa.CONCLUIDA && t.getPrazo().isBefore(LocalDate.now()))
                .count();
            double percentual = total == 0 ? 0 : (concluidas * 100.0) / total;

            relatorio.append("Projeto: ").append(projeto.getNome()).append("\n");
            relatorio.append("Gerente: ").append(projeto.getGerente().getNomeCompleto()).append("\n");
            relatorio.append("Status: ").append(projeto.getStatus()).append("\n");
            relatorio.append("Prazo previsto: ").append(projeto.getDataTerminoPrevista()).append("\n");
            relatorio.append("Total de tarefas: ").append(total).append("\n");
            relatorio.append("Tarefas concluidas: ").append(concluidas).append("\n");
            relatorio.append("Tarefas atrasadas: ").append(atrasadas).append("\n");
            relatorio.append(String.format("Desempenho: %.1f%% concluido%n", percentual));
            relatorio.append("----------------------------------------\n\n");
        }
        if (relatorio.isEmpty()) {
            return "Nenhum projeto cadastrado.";
        }
        return relatorio.toString();
    }
}
