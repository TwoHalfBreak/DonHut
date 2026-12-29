package DonHut.Screen;

import java.awt.*;
import javax.swing.*;

public class Role {

    private static final String STAFF_PASSWORD = "staff123"; 

    public Role(){
        JFrame frame = new JFrame("Role");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Choose one that suits you", SwingConstants.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JButton customer = new JButton("Customer");
        JButton staff = new JButton("Staff");

        customer.addActionListener(e -> {
            new Welcome();
            frame.dispose();
        });
        staff.addActionListener(e -> {
            JPasswordField passwordField = new JPasswordField();
                int result = JOptionPane.showConfirmDialog(
                        frame,
                        passwordField,
                        "Enter Staff Password",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

                if (result == JOptionPane.OK_OPTION) {
                    String enteredPassword = new String(passwordField.getPassword());
                    if (STAFF_PASSWORD.equals(enteredPassword)) {
                        new StaffMenu();
                        frame.dispose();
                    } else {
                        JOptionPane.showMessageDialog(
                                frame,
                                "Incorrect password. Access denied.",
                                "Login Failed",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
        });

        buttonPanel.add(customer);
        buttonPanel.add(staff);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

}
