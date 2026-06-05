package br.com.a3.gestaoprojetos.view;

import br.com.a3.gestaoprojetos.controller.UsuarioController;
import br.com.a3.gestaoprojetos.model.PerfilUsuario;
import br.com.a3.gestaoprojetos.model.Usuario;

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

public class UsuariosPanel extends JPanel {
    private final UsuarioController controller = new UsuarioController();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Nome", "CPF", "E-mail", "Cargo", "Login", "Perfil"}, 0);
    private final JTable table = new JTable(model);
    private final JTextField nomeField = new JTextField();
    private final JTextField cpfField = new JTextField();
    private final JTextField emailField = new JTextField();
    private final JTextField cargoField = new JTextField();
    private final JTextField loginField = new JTextField();
    private final JTextField senhaField = new JTextField();
    private final JComboBox<PerfilUsuario> perfilBox = new JComboBox<>(PerfilUsuario.values());
    private int selectedId;

    public UsuariosPanel() {
        setLayout(new BorderLayout(8, 8));
        add(form(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        table.getSelectionModel().addListSelectionListener(e -> preencherSelecao());
        refresh();
    }

    private JPanel form() {
        JPanel panel = new JPanel(new GridLayout(0, 4, 6, 6));
        panel.add(new JLabel("Nome completo"));
        panel.add(nomeField);
        panel.add(new JLabel("CPF"));
        panel.add(cpfField);
        panel.add(new JLabel("E-mail"));
        panel.add(emailField);
        panel.add(new JLabel("Cargo"));
        panel.add(cargoField);
        panel.add(new JLabel("Login"));
        panel.add(loginField);
        panel.add(new JLabel("Senha"));
        panel.add(senhaField);
        panel.add(new JLabel("Perfil"));
        panel.add(perfilBox);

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
            controller.salvar(selectedId, nomeField.getText(), cpfField.getText(), emailField.getText(), cargoField.getText(), loginField.getText(), senhaField.getText(), (PerfilUsuario) perfilBox.getSelectedItem());
            limpar();
            refresh();
        } catch (Exception e) {
            ViewUtils.showError(this, e);
        }
    }

    private void excluir() {
        if (selectedId == 0 || !ViewUtils.confirm(this, "Deseja excluir o usuario selecionado?")) {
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
        cpfField.setText(String.valueOf(model.getValueAt(row, 2)));
        emailField.setText(String.valueOf(model.getValueAt(row, 3)));
        cargoField.setText(String.valueOf(model.getValueAt(row, 4)));
        loginField.setText(String.valueOf(model.getValueAt(row, 5)));
        Usuario usuario = controller.buscarPorId(selectedId);
        senhaField.setText(usuario == null ? "" : usuario.getSenha());
        perfilBox.setSelectedItem(PerfilUsuario.valueOf(String.valueOf(model.getValueAt(row, 6))));
    }

    private void refresh() {
        model.setRowCount(0);
        for (Usuario usuario : controller.listar()) {
            model.addRow(new Object[]{usuario.getId(), usuario.getNomeCompleto(), usuario.getCpf(), usuario.getEmail(), usuario.getCargo(), usuario.getLogin(), usuario.getPerfil().name()});
        }
    }

    private void limpar() {
        selectedId = 0;
        nomeField.setText("");
        cpfField.setText("");
        emailField.setText("");
        cargoField.setText("");
        loginField.setText("");
        senhaField.setText("");
        perfilBox.setSelectedIndex(0);
        table.clearSelection();
    }
}
