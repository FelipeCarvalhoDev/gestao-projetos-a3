package br.com.a3.gestaoprojetos.view;

import br.com.a3.gestaoprojetos.controller.TarefaController;
import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.StatusTarefa;
import br.com.a3.gestaoprojetos.model.Tarefa;
import br.com.a3.gestaoprojetos.model.Usuario;
import br.com.a3.gestaoprojetos.repository.ProjetoRepository;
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

public class TarefasPanel extends JPanel {
    private final TarefaController controller = new TarefaController();
    private final ProjetoRepository projetoRepository = new ProjetoRepository();
    private final UsuarioRepository usuarioRepository = new UsuarioRepository();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Titulo", "Descricao", "Prazo", "Status", "Projeto", "Responsavel"}, 0);
    private final JTable table = new JTable(model);
    private final JTextField tituloField = new JTextField();
    private final JTextField descricaoField = new JTextField();
    private final JTextField prazoField = new JTextField("2026-06-05");
    private final JComboBox<StatusTarefa> statusBox = new JComboBox<>(StatusTarefa.values());
    private final JComboBox<Projeto> projetoBox = new JComboBox<>();
    private final JComboBox<Usuario> responsavelBox = new JComboBox<>();
    private int selectedId;

    public TarefasPanel() {
        setLayout(new BorderLayout(8, 8));
        add(form(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        table.getSelectionModel().addListSelectionListener(e -> preencherSelecao());
        refresh();
    }

    private JPanel form() {
        JPanel panel = new JPanel(new GridLayout(0, 4, 6, 6));
        panel.add(new JLabel("Titulo"));
        panel.add(tituloField);
        panel.add(new JLabel("Descricao"));
        panel.add(descricaoField);
        panel.add(new JLabel("Prazo"));
        panel.add(prazoField);
        panel.add(new JLabel("Status"));
        panel.add(statusBox);
        panel.add(new JLabel("Projeto"));
        panel.add(projetoBox);
        panel.add(new JLabel("Responsavel"));
        panel.add(responsavelBox);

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
            controller.salvar(selectedId, tituloField.getText(), descricaoField.getText(), ViewUtils.parseDate(prazoField.getText()), (StatusTarefa) statusBox.getSelectedItem(), (Projeto) projetoBox.getSelectedItem(), (Usuario) responsavelBox.getSelectedItem());
            limpar();
            refresh();
        } catch (Exception e) {
            ViewUtils.showError(this, e);
        }
    }

    private void excluir() {
        if (selectedId == 0 || !ViewUtils.confirm(this, "Deseja excluir a tarefa selecionada?")) {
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
        tituloField.setText(String.valueOf(model.getValueAt(row, 1)));
        descricaoField.setText(String.valueOf(model.getValueAt(row, 2)));
        prazoField.setText(String.valueOf(model.getValueAt(row, 3)));
        statusBox.setSelectedItem(StatusTarefa.valueOf(String.valueOf(model.getValueAt(row, 4))));
        selecionarProjeto(String.valueOf(model.getValueAt(row, 5)));
        selecionarResponsavel(String.valueOf(model.getValueAt(row, 6)));
    }

    private void selecionarProjeto(String nome) {
        for (int i = 0; i < projetoBox.getItemCount(); i++) {
            if (projetoBox.getItemAt(i).getNome().equals(nome)) {
                projetoBox.setSelectedIndex(i);
                return;
            }
        }
    }

    private void selecionarResponsavel(String nome) {
        for (int i = 0; i < responsavelBox.getItemCount(); i++) {
            if (responsavelBox.getItemAt(i).getNomeCompleto().equals(nome)) {
                responsavelBox.setSelectedIndex(i);
                return;
            }
        }
    }

    private void refresh() {
        List<Projeto> projetos = projetoRepository.listar();
        List<Usuario> usuarios = usuarioRepository.listar();
        projetoBox.setModel(new DefaultComboBoxModel<>(projetos.toArray(new Projeto[0])));
        responsavelBox.setModel(new DefaultComboBoxModel<>(usuarios.toArray(new Usuario[0])));

        model.setRowCount(0);
        for (Tarefa tarefa : controller.listar()) {
            model.addRow(new Object[]{tarefa.getId(), tarefa.getTitulo(), tarefa.getDescricao(), tarefa.getPrazo(), tarefa.getStatus().name(), tarefa.getProjeto().getNome(), tarefa.getResponsavel().getNomeCompleto()});
        }
    }

    private void limpar() {
        selectedId = 0;
        tituloField.setText("");
        descricaoField.setText("");
        prazoField.setText(LocalDate.now().plusDays(3).toString());
        statusBox.setSelectedIndex(0);
        if (projetoBox.getItemCount() > 0) {
            projetoBox.setSelectedIndex(0);
        }
        if (responsavelBox.getItemCount() > 0) {
            responsavelBox.setSelectedIndex(0);
        }
        table.clearSelection();
    }
}
