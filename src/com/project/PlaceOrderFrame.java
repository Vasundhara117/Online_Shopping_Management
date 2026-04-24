package com.project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PlaceOrderFrame extends JFrame {

    JTable table;
    JTextField userIdField, productIdField, quantityField;

    public PlaceOrderFrame() {
        setTitle("Place Order");
        setSize(700, 400);
        setLocationRelativeTo(null);

        // Table of products
        DefaultTableModel model = ReportDAO.getProductsTable();
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Fields
        userIdField = new JTextField();
        productIdField = new JTextField();
        productIdField.setEditable(false); // important
        quantityField = new JTextField();

        JButton selectBtn = new JButton("Select Product");
        JButton placeOrderBtn = new JButton("Place Order");
        JButton closeBtn = new JButton("Close");

        // Select product from table
        selectBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int productId = (int) table.getValueAt(row, 0);
                productIdField.setText(String.valueOf(productId));
            } else {
                JOptionPane.showMessageDialog(this, "Select a product first!");
            }
        });

        // Place order
        placeOrderBtn.addActionListener(e -> {
            try {
                int userId = Integer.parseInt(userIdField.getText());
                int productId = Integer.parseInt(productIdField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                ReportDAO.placeOrder(userId, productId, quantity);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please fill all fields correctly!");
            }
        });

        closeBtn.addActionListener(e -> dispose());

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.add(new JLabel("User ID:"));
        form.add(userIdField);
        form.add(new JLabel("Selected Product ID:"));
        form.add(productIdField);
        form.add(new JLabel("Quantity:"));
        form.add(quantityField);
        form.add(placeOrderBtn);
        form.add(closeBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(selectBtn, BorderLayout.NORTH);
        add(form, BorderLayout.SOUTH);

        setVisible(true);
    }
}