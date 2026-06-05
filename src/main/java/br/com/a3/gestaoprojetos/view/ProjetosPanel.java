package br.com.a3.gestaoprojetos.view;

import br.com.a3.gestaoprojetos.controller.ProjetoController;
import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.StatusProjeto;
import br.com.a3.gestaoprojetos.model.Usuario;
import br.com.a3.gestaoprojetos.repository.UsuarioRepository;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.List;

public class ProjetosPanel extends JPanel {
    private final ProjetoController controller = new ProjetoController();
    private final UsuarioRepository usuarioRepository = new UsuarioRepository();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Nome", "Descricao", "Inicio", "Termino", "Status", "Gerente"}, 0);
    private final JTable table = new JTable(model);
    private final JTextField nomeField = new JTextField();
    private final JTextField descricaoField = new JTextField();
    private final JTextField inicioField = new JTextField("2026-06-03");
    private final JTextField terminoField = new JTextField("2026-06-05");
    private final JComboBox<StatusProjeto> statusBox = new JComboBox<>(StatusProjeto.values());
    private final JComboBox<Usuario> gerenteBox = new JComboBox<>();
    private int selectedId;

    public ProjetosPanel() {
        setLayout(new BorderLayout(8, 8));
        add(form(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        table.getSelectionModel().addListSelectionListener(e -> preencherSelecao());
        refresh();
    }

    private JPanel form() {
        JPanel panel = new JPanel(new GridLayout(0, 4, 6, 6));
        panel.add(new JLabel("Nome"));
        panel.add(nomeField);
        panel.add(new JLabel("Descricao"));
        panel.add(descricaoField);
        panel.add(new JLabel("Data inicio"));
        panel.add(inicioField);
        panel.add(new JLabel("Data termino prevista"));
        panel.add(terminoField);
        panel.add(new JLabel("Status"));
        panel.add(statusBox);
        panel.add(new JLabel("Gerente"));
        panel.add(gerenteBox);

        JButton salvar = new JButton("Salvar");
        JButton novo = new JButton("Novo");
        JButton excluir = new JButton("Excluir");
        JButton atualizar = new JButton("Atualizar lista");
        salvar.addActionListener(e -> salvar());
        novo.addActionListener(e -> limpar());
        excluir.addActionListener(e -> excluir());
        atualizar.addActionListener(e -> refresh());
        panel.add(salvar);
        panel.add(novo);
        panel.add(excluir);
        panel.add(atualizar);
        return panel;
    }

    private void salvar() {
        try {
            controller.salvar(selectedId, nomeField.getText(), descricaoField.getText(), ViewUtils.parseDate(inicioField.getText()), ViewUtils.parseDate(terminoField.getText()), (StatusProjeto) statusBox.getSelectedItem(), (Usuario) gerenteBox.getSelectedItem());
            limpar();
            refresh();
        } catch (Exception e) {
            ViewUtils.showError(this, e);
        }
    }

    private void excluir() {
        if (selectedId == 0 || !ViewUtils.confirm(this, "Deseja excluir o projeto selecionado?")) {
            return;
        }
        try {
            controller.excluir(selectedId);
            limpar();
            refresh();
        } catch (Exception e) {
            ViewUtils.showError(this, e);
        }
    }

    private void preencherSelecao() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return;
        }
        selectedId = (int) model.getValueAt(row, 0);
        nomeField.setText(String.valueOf(model.getValueAt(row, 1)));
        descricaoField.setText(String.valueOf(model.getValueAt(row, 2)));
        inicioField.setText(String.valueOf(model.getValueAt(row, 3)));
        terminoField.setText(String.valueOf(model.getValueAt(row, 4)));
        statusBox.setSelectedItem(StatusProjeto.valueOf(String.valueOf(model.getValueAt(row, 5))));
        selecionarGerente(String.valueOf(model.getValueAt(row, 6)));
    }

    private void selecionarGerente(String nome) {
        for (int i = 0; i < gerenteBox.getItemCount(); i++) {
            if (gerenteBox.getItemAt(i).getNomeCompleto().equals(nome)) {
                gerenteBox.setSelectedIndex(i);
                return;
            }
        }
    }

    private void refresh() {
        List<Usuario> usuarios = usuarioRepository.listar();
        gerenteBox.setModel(new DefaultComboBoxModel<>(usuarios.toArray(new Usuario[0])));
        model.setRowCount(0);
        for (Projeto projeto : controller.listar()) {
            model.addRow(new Object[]{projeto.getId(), projeto.getNome(), projeto.getDescricao(), projeto.getDataInicio(), projeto.getDataTerminoPrevista(), projeto.getStatus().name(), projeto.getGerente().getNomeCompleto()});
        }
    }

    private void limpar() {
        selectedId = 0;
        nomeField.setText("");
        descricaoField.setText("");
        inicioField.setText(LocalDate.now().toString());
        terminoField.setText(LocalDate.now().plusDays(7).toString());
        statusBox.setSelectedIndex(0);
        if (gerenteBox.getItemCount() > 0) {
            gerenteBox.setSelectedIndex(0);
        }
        table.clearSelection();
    }
}
