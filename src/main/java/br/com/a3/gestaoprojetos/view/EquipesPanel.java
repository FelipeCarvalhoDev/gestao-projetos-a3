package br.com.a3.gestaoprojetos.view;

import br.com.a3.gestaoprojetos.controller.EquipeController;
import br.com.a3.gestaoprojetos.model.Equipe;
import br.com.a3.gestaoprojetos.model.Projeto;
import br.com.a3.gestaoprojetos.model.Usuario;
import br.com.a3.gestaoprojetos.repository.ProjetoRepository;
import br.com.a3.gestaoprojetos.repository.UsuarioRepository;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import java.util.stream.Collectors;

public class EquipesPanel extends JPanel {
    private final EquipeController controller = new EquipeController();
    private final UsuarioRepository usuarioRepository = new UsuarioRepository();
    private final ProjetoRepository projetoRepository = new ProjetoRepository();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Nome", "Descricao", "Membros", "Projetos"}, 0);
    private final JTable table = new JTable(model);
    private final JTextField nomeField = new JTextField();
    private final JTextField descricaoField = new JTextField();
    private final DefaultListModel<Usuario> membrosModel = new DefaultListModel<>();
    private final DefaultListModel<Projeto> projetosModel = new DefaultListModel<>();
    private final JList<Usuario> membrosList = new JList<>(membrosModel);
    private final JList<Projeto> projetosList = new JList<>(projetosModel);
    private int selectedId;

    public EquipesPanel() {
        setLayout(new BorderLayout(8, 8));
        membrosList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        projetosList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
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
        panel.add(new JLabel("Membros"));
        panel.add(new JScrollPane(membrosList));
        panel.add(new JLabel("Projetos vinculados"));
        panel.add(new JScrollPane(projetosList));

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
            controller.salvar(selectedId, nomeField.getText(), descricaoField.getText(), membrosList.getSelectedValuesList(), projetosList.getSelectedValuesList());
            limpar();
            refresh();
        } catch (Exception e) {
            ViewUtils.showError(this, e);
        }
    }

    private void excluir() {
        if (selectedId == 0 || !ViewUtils.confirm(this, "Deseja excluir a equipe selecionada?")) {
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
    }

    private void refresh() {
        membrosModel.clear();
        for (Usuario usuario : usuarioRepository.listar()) {
            membrosModel.addElement(usuario);
        }
        projetosModel.clear();
        for (Projeto projeto : projetoRepository.listar()) {
            projetosModel.addElement(projeto);
        }

        model.setRowCount(0);
        for (Equipe equipe : controller.listar()) {
            String membros = equipe.getMembros().stream().map(Usuario::getNomeCompleto).collect(Collectors.joining(", "));
            String projetos = equipe.getProjetos().stream().map(Projeto::getNome).collect(Collectors.joining(", "));
            model.addRow(new Object[]{equipe.getId(), equipe.getNome(), equipe.getDescricao(), membros, projetos});
        }
    }

    private void limpar() {
        selectedId = 0;
        nomeField.setText("");
        descricaoField.setText("");
        membrosList.clearSelection();
        projetosList.clearSelection();
        table.clearSelection();
    }
}
