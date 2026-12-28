package DonHut.Screen;

import java.awt.*;
import javax.swing.*;

public class MenuPage {
        private String orderType;

        public MenuPage(String orderType) {
                this.orderType = orderType;

                JFrame frame = new JFrame("Menu -" + orderType);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(700, 500);
                frame.setLocationRelativeTo(null);

                JPanel mainPanel = new JPanel(new BorderLayout());

                JLabel title = new JLabel("Menu", SwingConstants.CENTER);

                JTabbedPane tab = new JTabbedPane();
                tab.addTab("Donuts", createCategory(
                                new String[] { "Glazed", "Chocolate", "Vanilla Frosted", "Red Velvet", "Oreo",
                                                "Lemon Filled" },
                                new double[] { 1.50, 3.00, 3.00, 3.50, 3.50, 3.50 }));
                tab.addTab("Drinks", createCategory(
                                new String[] { "Espresso", "Chocolate", "Matcha latte", "Green tea", "Iced Lemon Tea",
                                                "Iced Coffe" },
                                new double[] { 7.50, 8.00, 9.00, 8.50, 7.50, 7.00 }));

                mainPanel.add(title, BorderLayout.NORTH);
                mainPanel.add(tab, BorderLayout.CENTER);

                frame.add(mainPanel);
                frame.setVisible(true);
        }

        private JScrollPane createCategory(String[] names, double[] prices) {
                JPanel grid = new JPanel(new GridLayout(0, 3, 10, 10));
                grid.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

                for (int i = 0; i < names.length; i++) {
                        String name = names[i];
                        double price = prices[i];

                        JButton button = new JButton("<html>" + name + "<br>RM"
                                        + String.format("%.2f", price) + "</html>");
                        button.setPreferredSize(new Dimension(150, 80));

                        grid.add(button);
                }

                JPanel wrapper = new JPanel(new BorderLayout());
                wrapper.add(grid, BorderLayout.NORTH);
                return new JScrollPane(wrapper);
        }
}