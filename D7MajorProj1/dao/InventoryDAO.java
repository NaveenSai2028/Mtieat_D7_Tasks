package dao;

import interfaces.InventoryOperations;
import model.StockHistory;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class InventoryDAO implements InventoryOperations {
    @Override
    public boolean addStock(int productId, int addedQuantity) {
        String updateSql = "UPDATE products SET stock_quantity = stock_quantity + ? WHERE product_id = ?";
        String historySql = "INSERT INTO stock_history (product_id, change_type, quantity, change_date) VALUES (?, 'STOCK_IN', ?, ?)";
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(updateSql)) {
                ps1.setInt(1, addedQuantity);
                ps1.setInt(2, productId);
                if (ps1.executeUpdate() == 0) {
                    throw new SQLException("Product ID not found.");
                }
            }

            try (PreparedStatement ps2 = con.prepareStatement(historySql)) {
                ps2.setInt(1, productId);
                ps2.setInt(2, addedQuantity);
                ps2.setDate(3, new java.sql.Date(System.currentTimeMillis()));
                ps2.executeUpdate();
            }

            con.commit();
            return true;
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    System.out.println("Rollback Error: " + ex.getMessage());
                }
            }
            return false;
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    System.out.println("Connection Error: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public List<StockHistory> getStockHistory() {
        List<StockHistory> list = new ArrayList<>();
        String sql = "SELECT * FROM stock_history ORDER BY history_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new StockHistory(
                    rs.getInt("history_id"),
                    rs.getInt("product_id"),
                    rs.getString("change_type"),
                    rs.getInt("quantity"),
                    rs.getDate("change_date")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }
}