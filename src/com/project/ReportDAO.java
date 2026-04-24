package com.project;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class ReportDAO {

    public static DefaultTableModel getTableModel(String query) {
        DefaultTableModel model = new DefaultTableModel();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(meta.getColumnName(i));
            }

            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                model.addRow(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return model;
    }

    public static DefaultTableModel getUsersTable() {
        String query = "SELECT user_id, name, email, phone, address FROM users";
        return getTableModel(query);
    }

    public static DefaultTableModel getCategoriesTable() {
        String query = "SELECT category_id, category_name FROM category";
        return getTableModel(query);
    }

    public static DefaultTableModel getProductsTable() {
        String query = "SELECT p.product_id, p.product_name, p.price, p.stock_quantity, c.category_name " +
                       "FROM products p JOIN category c ON p.category_id = c.category_id";
        return getTableModel(query);
    }

    public static DefaultTableModel getOrdersTable() {
        String query = "SELECT o.order_id, u.name, o.order_date, o.total_amount, o.order_status " +
                       "FROM orders o JOIN users u ON o.user_id = u.user_id";
        return getTableModel(query);
    }

    public static DefaultTableModel getPaymentsTable() {
        String query = "SELECT payment_id, order_id, payment_date, amount, payment_method, payment_status FROM payments";
        return getTableModel(query);
    }

    public static DefaultTableModel getLowStockTable() {
        String query = "SELECT product_id, product_name, stock_quantity FROM products WHERE stock_quantity < 10";
        return getTableModel(query);
    }

    public static DefaultTableModel getUserOrderHistoryTable(int userId) {
        String query = "SELECT o.order_id, o.order_date, o.total_amount, o.order_status " +
                       "FROM orders o " +
                       "WHERE o.user_id = " + userId + " " +
                       "ORDER BY o.order_date";
        return getTableModel(query);
    }

    public static DefaultTableModel getMonthlySalesTable(int month, int year) {
        String query = "SELECT COUNT(order_id) AS total_orders, SUM(total_amount) AS total_sales " +
                       "FROM orders WHERE MONTH(order_date) = " + month + " AND YEAR(order_date) = " + year;
        return getTableModel(query);
    }

    public static DefaultTableModel getProductWiseSalesTable(int month, int year) {
        String query = "SELECT p.product_name, SUM(oi.quantity) AS total_sold, SUM(oi.subtotal) AS revenue " +
                       "FROM order_items oi " +
                       "JOIN products p ON oi.product_id = p.product_id " +
                       "JOIN orders o ON oi.order_id = o.order_id " +
                       "WHERE MONTH(o.order_date) = " + month + " AND YEAR(o.order_date) = " + year + " " +
                       "GROUP BY p.product_id, p.product_name " +
                       "ORDER BY total_sold DESC";
        return getTableModel(query);
    }

    public static DefaultTableModel getCategoryWiseSalesTable(int month, int year) {
        String query = "SELECT c.category_name, SUM(oi.subtotal) AS category_sales " +
                       "FROM order_items oi " +
                       "JOIN products p ON oi.product_id = p.product_id " +
                       "JOIN category c ON p.category_id = c.category_id " +
                       "JOIN orders o ON oi.order_id = o.order_id " +
                       "WHERE MONTH(o.order_date) = " + month + " AND YEAR(o.order_date) = " + year + " " +
                       "GROUP BY c.category_id, c.category_name " +
                       "ORDER BY category_sales DESC";
        return getTableModel(query);
    }

    public static DefaultTableModel getMonthlyPaymentTable(int month, int year) {
        String query = "SELECT COUNT(payment_id) AS total_payments, SUM(amount) AS total_received " +
                       "FROM payments WHERE MONTH(payment_date) = " + month + " AND YEAR(payment_date) = " + year;
        return getTableModel(query);
    }

    public static void addProduct(String productName, double price, int stockQuantity, int categoryId) {
        String query = "INSERT INTO products (product_name, price, stock_quantity, category_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, productName);
            ps.setDouble(2, price);
            ps.setInt(3, stockQuantity);
            ps.setInt(4, categoryId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Product added successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to add product.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error while adding product.");
        }
    }
    
    public static void placeOrder(int userId, int productId, int quantity) {
        String getProductQuery = "SELECT price, stock_quantity FROM products WHERE product_id = ?";
        String insertOrderQuery = "INSERT INTO orders (user_id, order_date, total_amount, order_status, shipping_address) VALUES (?, CURDATE(), ?, 'Placed', 'Default Address')";
        String insertOrderItemQuery = "INSERT INTO order_items (order_id, product_id, quantity, subtotal) VALUES (?, ?, ?, ?)";
        String updateStockQuery = "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ?";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            double price = 0;
            int stock = 0;

            // 1. Check product and stock
            try (PreparedStatement ps = conn.prepareStatement(getProductQuery)) {
                ps.setInt(1, productId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    price = rs.getDouble("price");
                    stock = rs.getInt("stock_quantity");
                } else {
                    JOptionPane.showMessageDialog(null, "Product not found!");
                    return;
                }
            }

            if (quantity > stock) {
                JOptionPane.showMessageDialog(null, "Insufficient stock!");
                return;
            }

            double subtotal = price * quantity;
            int orderId = 0;

            // 2. Insert into orders
            try (PreparedStatement ps = conn.prepareStatement(insertOrderQuery, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, userId);
                ps.setDouble(2, subtotal);
                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    orderId = rs.getInt(1);
                }
            }

            // 3. Insert into order_items
            try (PreparedStatement ps = conn.prepareStatement(insertOrderItemQuery)) {
                ps.setInt(1, orderId);
                ps.setInt(2, productId);
                ps.setInt(3, quantity);
                ps.setDouble(4, subtotal);
                ps.executeUpdate();
            }

            // 4. Update stock
            try (PreparedStatement ps = conn.prepareStatement(updateStockQuery)) {
                ps.setInt(1, quantity);
                ps.setInt(2, productId);
                ps.executeUpdate();
            }

            conn.commit();
            JOptionPane.showMessageDialog(null, "Order placed successfully! Order ID: " + orderId);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error while placing order.");
        }
    }
}