package br.com.a3.gestaoprojetos.view;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Sistema de Gestao de Projetos e Equipes");
        // Tamanho escolhido para caber bem na tela do notebook durante a apresentacao.
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Usuarios", new UsuariosPanel());
        abas.addTab("Projetos", new ProjetosPanel());
        abas.addTab("Equipes", new EquipesPanel());
        abas.addTab("Tarefas", new TarefasPanel());
        abas.addTab("Relatorios", new RelatoriosPanel());
        add(abas, BorderLayout.CENTER);
    }
}
