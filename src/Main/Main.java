package Main;
import Controller.KaryawanController;

import javax.swing.SwingUtilities;
import view.ViewData;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ViewData view = new ViewData();
            new KaryawanController(view);
            view.setVisible(true);
        });
    }
}