package com.project;

import javax.swing.*;
import java.awt.*;

public class AddProductFrame extends JFrame {

    public AddProductFrame() {
        setTitle("Add Product");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JLabel nameLabel = new JLabel("Product Name:");
        JLabel priceLabel = new JLabel("Price:");
        JLabel stockLabel = new JLabel("Stock Quantity:");
        JLabel categoryLabel = new JLabel("Category ID:");

        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField stockField = new JTextField();
        JTextField categoryField = new JTextField();

        JButton addBtn = new JButton("Add Product");
        JButton closeBtn = new JButton("Close");

        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                int stock = Integer.parseInt(stockField.getText());
                int categoryId = Integer.parseInt(categoryField.getText());

                if (name.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Product name cannot be empty.");
                    return;
                }

                ReportDAO.addProduct(name, price, stock, categoryId);

                nameField.setText("");
                priceField.setText("");
                stockField.setText("");
                categoryField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid details.");
            }
        });

        closeBtn.addActionListener(e -> dispose());

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(priceLabel);
        panel.add(priceField);
        panel.add(stockLabel);
        panel.add(stockField);
        panel.add(categoryLabel);
        panel.add(categoryField);
        panel.add(addBtn);
        panel.add(closeBtn);

        add(panel);
        setVisible(true);
    }
}