package br.com.a3.gestaoprojetos.view;

import br.com.a3.gestaoprojetos.controller.RelatorioController;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Font;

public class RelatoriosPanel extends JPanel {
    private final RelatorioController controller = new RelatorioController();
    private final JTextArea area = new JTextArea();

    public RelatoriosPanel() {
        setLayout(new BorderLayout(8, 8));
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JButton gerar = new JButton("Gerar relatorio de desempenho");
        gerar.addActionListener(e -> area.setText(controller.gerarRelatorio()));
        add(gerar, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        area.setText(controller.gerarRelatorio());
    }
}
