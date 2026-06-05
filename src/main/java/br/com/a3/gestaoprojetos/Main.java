package br.com.a3.gestaoprojetos;

import br.com.a3.gestaoprojetos.database.Database;
import br.com.a3.gestaoprojetos.view.MainFrame;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Database.initialize();
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
