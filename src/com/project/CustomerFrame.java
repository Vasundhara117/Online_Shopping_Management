package com.project;

import javax.swing.*;
import java.awt.*;

public class CustomerFrame extends JFrame {

    public CustomerFrame() {
        setTitle("Customer Menu");
        setSize(420, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel note = new JLabel("Use your registered User ID for orders", SwingConstants.CENTER);

        JButton viewProductsBtn = new JButton("View Products");
        JButton viewCategoriesBtn = new JButton("View Categories");
        JButton placeOrderBtn = new JButton("Place Order");
        JButton viewMyOrdersBtn = new JButton("View My Orders (by User ID)");
        JButton backBtn = new JButton("Back");

        viewProductsBtn.addActionListener(e ->
                new TableFrame("Products", ReportDAO.getProductsTable()));

        viewCategoriesBtn.addActionListener(e ->
                new TableFrame("Categories", ReportDAO.getCategoriesTable()));

        placeOrderBtn.addActionListener(e -> new PlaceOrderFrame());

        viewMyOrdersBtn.addActionListener(e -> {
            String userIdStr = JOptionPane.showInputDialog(this, "Enter your User ID:");
            if (userIdStr != null) {
                try {
                    int userId = Integer.parseInt(userIdStr);
                    new TableFrame("My Orders", ReportDAO.getUserOrderHistoryTable(userId));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid User ID!");
                }
            }
        });

        backBtn.addActionListener(e -> {
            new HomeFrame();
            dispose();
        });

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.add(viewProductsBtn);
        panel.add(viewCategoriesBtn);
        panel.add(placeOrderBtn);
        panel.add(viewMyOrdersBtn);
        panel.add(backBtn);

        setLayout(new BorderLayout());
        add(note, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }
}