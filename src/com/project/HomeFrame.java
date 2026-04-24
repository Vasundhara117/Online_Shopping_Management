package com.project;

import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {

    public HomeFrame() {
        setTitle("Online Shopping Management System");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("ONLINE SHOPPING MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton customerBtn = new JButton("Customer");
        JButton adminBtn = new JButton("Admin");
        JButton exitBtn = new JButton("Exit");

        customerBtn.addActionListener(e -> {
            new CustomerFrame();
            dispose();
        });

        adminBtn.addActionListener(e -> {
            new AdminFrame();
            dispose();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        buttonPanel.add(customerBtn);
        buttonPanel.add(adminBtn);
        buttonPanel.add(exitBtn);

        setLayout(new BorderLayout(10, 10));
        add(title, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}