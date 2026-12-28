package DonHut;

import javax.swing.SwingUtilities;
import DonHut.Screen.Welcome;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Welcome();
        });
    }
}
