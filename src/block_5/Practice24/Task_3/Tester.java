package block_5.Practice24.Task_3;

import javax.swing.SwingUtilities;

public class Tester {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Editor(new CreateTextDocument()).setVisible(true));
    }
}

