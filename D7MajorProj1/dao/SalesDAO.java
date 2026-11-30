package dao;

import interfaces.SalesOperations;
import model.*;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class SalesDAO implements SalesOperations {
    @Override
    public int getNextSaleId() {
        String sql = "SELECT COALESCE(MAX(sale_id), 1000) + 1 FROM sales";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return 1001;
    }

    @Override
    public boolean checkoutTransaction(Sale sale, List<CartItem> items) {
        String insertSaleSql = "INSERT INTO sales (sale_id, customer_id, sale_date, total_amount, payment_mode) VALUES (?, ?, ?, ?, ?)";
        String insertItemSql = "INSERT INTO sale_items (sale_id, product_id, quantity, price, subtotal) VALUES (?, ?, ?, ?, ?)";
        String updateStockSql = "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ? AND stock_quantity >= ?";
        String insertHistorySql = "INSERT INTO stock_history (product_id, change_type, quantity, change_date) VALUES (?, 'SALE', ?, ?)";

        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            try (PreparedStatement psSale = con.prepareStatement(insertSaleSql)) {
                psSale.setInt(1, sale.getSaleId());
                psSale.setInt(2, sale.getCustomerId());
                psSale.setDate(3, sale.getSaleDate());
                psSale.setDouble(4, sale.getTotalAmount());
                psSale.setString(5, sale.getPaymentMode());
                psSale.executeUpdate();
            }

            try (PreparedStatement psItem = con.prepareStatement(insertItemSql);
                 PreparedStatement psStock = con.prepareStatement(updateStockSql);
                 PreparedStatement psHistory = con.prepareStatement(insertHistorySql)) {

                for (CartItem item : items) {
                    int prodId = item.getProduct().getProductId();
                    int qty = item.getQuantity();
                    double price = item.getProduct().getPrice();
                    double subtotal = item.getSubtotal();

                    psStock.setInt(1, qty);
                    psStock.setInt(2, prodId);
                    psStock.setInt(3, qty);
                    int updated = psStock.executeUpdate();
                    if (updated == 0) {
                        throw new SQLException("Insufficient stock for Product ID: " + prodId);
                    }

                    psItem.setInt(1, sale.getSaleId());
                    psItem.setInt(2, prodId);
                    psItem.setInt(3, qty);
                    psItem.setDouble(4, price);
                    psItem.setDouble(5, subtotal);
                    psItem.executeUpdate();

                    psHistory.setInt(1, prodId);
                    psHistory.setInt(2, qty);
                    psHistory.setDate(3, sale.getSaleDate());
                    psHistory.executeUpdate();
                }
            }

            con.commit();
            return true;
        } catch (SQLException e) {
            System.out.println("Transaction Failed (Rolling Back): " + e.getMessage());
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
                    System.out.println("Connection Close Error: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public LinkedHashMap<Integer, Sale> viewAllSales() {
        LinkedHashMap<Integer, Sale> map = new LinkedHashMap<>();
        String sql = "SELECT * FROM sales ORDER BY sale_id ASC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("sale_id");
                map.put(id, new Sale(
                    id,
                    rs.getInt("customer_id"),
                    rs.getDate("sale_date"),
                    rs.getDouble("total_amount"),
                    rs.getString("payment_mode")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return map;
    }

    @Override
    public Sale searchSaleById(int saleId) {
        String sql = "SELECT * FROM sales WHERE sale_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, saleId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Sale(
                        rs.getInt("sale_id"),
                        rs.getInt("customer_id"),
                        rs.getDate("sale_date"),
                        rs.getDouble("total_amount"),
                        rs.getString("payment_mode")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Sale> getSalesByCustomer(int customerId) {
        List<Sale> list = new ArrayList<>();
        String sql = "SELECT * FROM sales WHERE customer_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Sale(
                        rs.getInt("sale_id"),
                        rs.getInt("customer_id"),
                        rs.getDate("sale_date"),
                        rs.getDouble("total_amount"),
                        rs.getString("payment_mode")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<SaleItem> getSaleItemsBySaleId(int saleId) {
        List<SaleItem> list = new ArrayList<>();
        String sql = "SELECT * FROM sale_items WHERE sale_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, saleId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SaleItem(
                        rs.getInt("sale_item_id"),
                        rs.getInt("sale_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getDouble("subtotal")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    public List<SaleItem> getAllSaleItems() {
        List<SaleItem> list = new ArrayList<>();
        String sql = "SELECT * FROM sale_items";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new SaleItem(
                    rs.getInt("sale_item_id"),
                    rs.getInt("sale_id"),
                    rs.getInt("product_id"),
                    rs.getInt("quantity"),
                    rs.getDouble("price"),
                    rs.getDouble("subtotal")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }
}