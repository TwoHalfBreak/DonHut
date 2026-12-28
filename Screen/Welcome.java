package DonHut.Screen;

import java.awt.*;
import javax.swing.*;

public class Welcome {
    public Welcome() {
        JFrame frame = new JFrame("Welcome");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 400);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Choose one option", SwingConstants.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JButton dineIn = new JButton("Dine in");
        JButton takeAway = new JButton("Take away");

        buttonPanel.add(dineIn);
        buttonPanel.add(takeAway);

        dineIn.addActionListener(e -> {
            new MenuPage("Dine In");
            frame.dispose();
        });

        takeAway.addActionListener(e -> {
            new MenuPage("Take Away");
            frame.dispose();
        });

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}