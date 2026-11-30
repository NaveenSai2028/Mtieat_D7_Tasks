package service;

import dao.SalesDAO;
import model.*;
import java.util.*;

public class ReportService {
    private SalesDAO salesDAO = new SalesDAO();

    public void generateTotalInventoryReport(ProductService productService) {
        System.out.println("\n--- TOTAL INVENTORY REPORT ---");
        productService.viewAllProducts();
    }

    public void generateLowStockReport(ProductService productService) {
        System.out.println("\n--- LOW STOCK REPORT (< 10) ---");
        productService.displayLowStockProducts();
    }

    public void generateCategoryReport(ProductService productService) {
        System.out.println("\n--- CATEGORY REPORT ---");
        productService.displayUniqueCategories();
    }

    public void generateRevenueReport(BillingService billingService) {
        System.out.println("\n--- REVENUE REPORT ---");
        billingService.displaySalesSummaryStats();
    }

    public void generateProductSalesAndBestSellersReport(ProductService productService) {
        System.out.println("\n--- PRODUCT-WISE SALES & BEST SELLERS REPORT ---");
        List<SaleItem> allItems = salesDAO.getAllSaleItems();
        HashMap<Integer, Integer> qtySoldMap = new HashMap<>();

        for (SaleItem item : allItems) {
            qtySoldMap.put(item.getProductId(), qtySoldMap.getOrDefault(item.getProductId(), 0) + item.getQuantity());
        }

        List> sortedEntries = new ArrayList<>(qtySoldMap.entrySet());
        sortedEntries.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        HashMap<Integer, Product> prodMap = productService.getProductMap();
        for (Map.Entry<Integer, Integer> entry : sortedEntries) {
            Product p = prodMap.get(entry.getKey());
            String name = (p != null) ? p.getProductName() : "Product #" + entry.getKey();
            System.out.println("Product ID: " + entry.getKey() + " | Name: " + name + " | Total Units Sold: " + entry.getValue());
        }
    }

    public void generatePaymentReport(BillingService billingService) {
        System.out.println("\n--- PAYMENT MODE REPORT ---");
        LinkedHashMap<Integer, Sale> sales = billingService.getSalesMap();
        HashMap<String, Double> paymentTotals = new HashMap<>();
        paymentTotals.put("Cash", 0.0);
        paymentTotals.put("UPI", 0.0);
        paymentTotals.put("Card", 0.0);

        for (Sale s : sales.values()) {
            String mode = s.getPaymentMode();
            paymentTotals.put(mode, paymentTotals.getOrDefault(mode, 0.0) + s.getTotalAmount());
        }

        for (Map.Entry<String, Double> entry : paymentTotals.entrySet()) {
            System.out.println(entry.getKey() + " Total: Rs." + String.format("%.2f", entry.getValue()));
        }
    }

    public void generateCustomerReport(CustomerService customerService, BillingService billingService, int customerId) {
        System.out.println("\n--- CUSTOMER PURCHASE REPORT ---");
        Customer c = customerService.searchById(customerId);
        if (c != null) {
            customerService.printCustomer(c);
            billingService.displayCustomerHistory(customerId);
        } else {
            System.out.println("Customer not found.");
        }
    }

    public void generateRecentTransactionsReport(BillingService billingService) {
        System.out.println("\n--- RECENT TRANSACTIONS REPORT ---");
        LinkedHashMap<Integer, Sale> sales = billingService.getSalesMap();
        List<Sale> list = new ArrayList<>(sales.values());
        int start = Math.max(0, list.size() - 5);
        for (int i = list.size() - 1; i >= start; i--) {
            Sale s = list.get(i);
            System.out.println("Sale ID: " + s.getSaleId() + " | Date: " + s.getSaleDate() + " | Amount: Rs." + s.getTotalAmount() + " | Mode: " + s.getPaymentMode());
        }
    }

    public void generateStockHistoryReport(ProductService productService) {
        System.out.println("\n--- STOCK HISTORY REPORT ---");
        productService.displayStockHistory();
    }
}