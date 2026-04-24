package com.project;

import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {

    public AdminFrame() {
        setTitle("Admin Menu");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton usersBtn = new JButton("View Users");
        JButton categoriesBtn = new JButton("View Categories");
        JButton productsBtn = new JButton("View Products");
        JButton addProductBtn = new JButton("Add Product");
        JButton ordersBtn = new JButton("View Orders");
        JButton paymentsBtn = new JButton("View Payments");
        JButton reportsBtn = new JButton("Reports");
        JButton backBtn = new JButton("Back");

        usersBtn.addActionListener(e -> new TableFrame("Users", ReportDAO.getUsersTable()));
        categoriesBtn.addActionListener(e -> new TableFrame("Categories", ReportDAO.getCategoriesTable()));
        productsBtn.addActionListener(e -> new TableFrame("Products", ReportDAO.getProductsTable()));
        addProductBtn.addActionListener(e -> new AddProductFrame());
        ordersBtn.addActionListener(e -> new TableFrame("Orders", ReportDAO.getOrdersTable()));
        paymentsBtn.addActionListener(e -> new TableFrame("Payments", ReportDAO.getPaymentsTable()));
        reportsBtn.addActionListener(e -> new ReportsFrame());

        backBtn.addActionListener(e -> {
            new HomeFrame();
            dispose();
        });

        JPanel panel = new JPanel(new GridLayout(8, 1, 10, 10));
        panel.add(usersBtn);
        panel.add(categoriesBtn);
        panel.add(productsBtn);
        panel.add(addProductBtn);
        panel.add(ordersBtn);
        panel.add(paymentsBtn);
        panel.add(reportsBtn);
        panel.add(backBtn);

        add(panel);
        setVisible(true);
    }
}