package DonHut.Screen;

import DonHut.ModelClass.Order;
import DonHut.ModelClass.Donut;
import DonHut.ModelClass.Drink;

import java.awt.*;
import javax.swing.*;

public class MenuPage {
        private Order order;
        private JLabel label = new JLabel("Total: RM0.00");

        public MenuPage(Order order) {
                this.order = order;

                JFrame frame = new JFrame("Menu -" + order.getOrderType());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(700, 500);
                frame.setLocationRelativeTo(null);

                JPanel mainPanel = new JPanel(new BorderLayout());

                JLabel title = new JLabel("Menu -" + order.getOrderType(), SwingConstants.CENTER);

                JPanel panel2 = new JPanel();

                JTabbedPane tab = new JTabbedPane();
                tab.addTab("Donuts", createCategory(
                                new String[] { "Glazed", "Chocolate", "Vanilla Frosted", "Red Velvet", "Oreo",
                                                "Lemon Filled" },
                                new double[] { 1.50, 3.00, 3.00, 3.50, 3.50, 3.50 },
                                true));
                tab.addTab("Drinks", createCategory(
                                new String[] { "Espresso", "Chocolate", "Matcha latte", "Green tea", "Iced Lemon Tea",
                                                "Iced Coffee" },
                                new double[] { 7.50, 8.00, 9.00, 8.50, 7.50, 7.00 },
                                false));

                mainPanel.add(title, BorderLayout.NORTH);
                mainPanel.add(tab, BorderLayout.CENTER);
                mainPanel.add(panel2, BorderLayout.SOUTH);
                panel2.add(label);

                frame.add(mainPanel);
                frame.setVisible(true);
        }

        private JScrollPane createCategory(String[] names, double[] prices, boolean isDonut) {
                JPanel grid = new JPanel(new GridLayout(0, 3, 10, 10));
                grid.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

                for (int i = 0; i < names.length; i++) {
                        String name = names[i];
                        double price = prices[i];

                        JButton button = new JButton("<html>" + name + "<br>RM"
                                        + String.format("%.2f", price) + "</html>");
                        button.setPreferredSize(new Dimension(150, 80));
                        button.addActionListener(e -> {
                                if (isDonut) {
                                        order.addDonut(new Donut(name, price));
                                } else {
                                        order.addDrink(new Drink(name, price));
                                }
                                label.setText(String.format("Total: RM %.2f", order.getTotal()));
                        });

                        grid.add(button);
                }

                JPanel wrapper = new JPanel(new BorderLayout());
                wrapper.add(grid, BorderLayout.NORTH);
                return new JScrollPane(wrapper);
        }
}