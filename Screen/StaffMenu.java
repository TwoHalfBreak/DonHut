package DonHut.Screen;

import java.awt.*;
import javax.swing.*;

public class StaffMenu {
    public StaffMenu() {
        JFrame frame = new JFrame("Staff Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Staff Menu", SwingConstants.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JPanel buttonAct = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JButton checkItem = new JButton("Check Item");
        JButton checkOrder = new JButton("Check Order");
        JButton back = new JButton("Back");
        JButton exit = new JButton("Exit");

        checkItem.addActionListener(e -> {
            // New Page for checking number of item stcoked
        });

        checkOrder.addActionListener(e -> {
            // Page for checking order history + can be updated by customer purchase
        });

        back.addActionListener(e -> {
            new Role();
            frame.dispose();
        });

        exit.addActionListener(e -> {
            frame.dispose();
        });

        buttonPanel.add(checkItem);
        buttonPanel.add(checkOrder);
        buttonAct.add(back);
        buttonAct.add(exit);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(buttonAct, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}
