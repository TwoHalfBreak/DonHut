package DonHut.Screen;

import java.awt.*;
import javax.swing.*;

import DonHut.ModelClass.Order;

public class Welcome {
    public Welcome() {
        JFrame frame = new JFrame("Welcome");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 400);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Choose one option", SwingConstants.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JPanel buttonAct = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JButton dineIn = new JButton("Dine in");
        JButton takeAway = new JButton("Take away");
        JButton back = new JButton("Back");
        JButton exit = new JButton("Exit");

        buttonPanel.add(dineIn);
        buttonPanel.add(takeAway);
        buttonAct.add(back);
        buttonAct.add(exit);

        dineIn.addActionListener(e -> {
            Order order = new Order("Dine In");
            new MenuPage(order);
            frame.dispose();
        });

        takeAway.addActionListener(e -> {
            Order order = new Order("Take Away");
            new MenuPage(order);
            frame.dispose();
        });

        back.addActionListener(e -> {
            new Role();
            frame.dispose();
        });

        exit.addActionListener(e -> frame.dispose());

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(buttonAct, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}