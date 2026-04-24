package com.project;

import javax.swing.*;
import java.awt.*;

public class ReportsFrame extends JFrame {

    public ReportsFrame() {
        setTitle("Reports Menu");
        setSize(450, 350);
        setLocationRelativeTo(null);

        JButton monthlySalesBtn = new JButton("Monthly Sales Report");
        JButton productSalesBtn = new JButton("Product-wise Sales Report");
        JButton categorySalesBtn = new JButton("Category-wise Sales Report");
        JButton monthlyPaymentBtn = new JButton("Monthly Payment Report");
        JButton lowStockBtn = new JButton("Low Stock Report");
        JButton closeBtn = new JButton("Close");

        monthlySalesBtn.addActionListener(e -> {
            String monthStr = JOptionPane.showInputDialog(this, "Enter month (1-12):");
            String yearStr = JOptionPane.showInputDialog(this, "Enter year:");
            if (monthStr != null && yearStr != null) {
                try {
                    int month = Integer.parseInt(monthStr);
                    int year = Integer.parseInt(yearStr);
                    new TableFrame("Monthly Sales Report", ReportDAO.getMonthlySalesTable(month, year));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid input!");
                }
            }
        });

        productSalesBtn.addActionListener(e -> {
            String monthStr = JOptionPane.showInputDialog(this, "Enter month (1-12):");
            String yearStr = JOptionPane.showInputDialog(this, "Enter year:");
            if (monthStr != null && yearStr != null) {
                try {
                    int month = Integer.parseInt(monthStr);
                    int year = Integer.parseInt(yearStr);
                    new TableFrame("Product-wise Sales Report", ReportDAO.getProductWiseSalesTable(month, year));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid input!");
                }
            }
        });

        categorySalesBtn.addActionListener(e -> {
            String monthStr = JOptionPane.showInputDialog(this, "Enter month (1-12):");
            String yearStr = JOptionPane.showInputDialog(this, "Enter year:");
            if (monthStr != null && yearStr != null) {
                try {
                    int month = Integer.parseInt(monthStr);
                    int year = Integer.parseInt(yearStr);
                    new TableFrame("Category-wise Sales Report", ReportDAO.getCategoryWiseSalesTable(month, year));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid input!");
                }
            }
        });

        monthlyPaymentBtn.addActionListener(e -> {
            String monthStr = JOptionPane.showInputDialog(this, "Enter month (1-12):");
            String yearStr = JOptionPane.showInputDialog(this, "Enter year:");
            if (monthStr != null && yearStr != null) {
                try {
                    int month = Integer.parseInt(monthStr);
                    int year = Integer.parseInt(yearStr);
                    new TableFrame("Monthly Payment Report", ReportDAO.getMonthlyPaymentTable(month, year));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid input!");
                }
            }
        });

        lowStockBtn.addActionListener(e ->
                new TableFrame("Low Stock Report", ReportDAO.getLowStockTable()));

        closeBtn.addActionListener(e -> dispose());

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.add(monthlySalesBtn);
        panel.add(productSalesBtn);
        panel.add(categorySalesBtn);
        panel.add(monthlyPaymentBtn);
        panel.add(lowStockBtn);
        panel.add(closeBtn);

        add(panel);
        setVisible(true);
    }
}