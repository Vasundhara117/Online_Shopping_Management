package com.project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TableFrame extends JFrame {

    public TableFrame(String title, DefaultTableModel model) {
        setTitle(title);
        setSize(850, 400);
        setLocationRelativeTo(null);

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JLabel heading = new JLabel(title, SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        setLayout(new BorderLayout());
        add(heading, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}