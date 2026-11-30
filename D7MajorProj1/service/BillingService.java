package service;

import dao.SalesDAO;
import model.*;
import payment.*;
import java.sql.Date;
import java.util.*;

public class BillingService {
    private SalesDAO salesDAO = new SalesDAO();
    private LinkedHashMap<Integer, Sale> salesMap = new LinkedHashMap<>();

    public BillingService() {
        syncSales();
    }

    public void syncSales() {
        salesMap = salesDAO.viewAllSales();
    }

    public void checkout(CartService cartService, ProductService productService, int paymentChoice) {
        ShoppingCart cart = cartService.getCart();
        if (cart.getSelectedCustomer() == null) {
            System.out.println("Please select a customer before checkout.");
            return;
        }
        if (cart.getItems().isEmpty()) {
            System.out.println("Cart is empty. Add products before checkout.");
            return;
        }

        double totalAmount = cartService.calculateTotal();
        Payment payment;
        if (paymentChoice == 1) {
            payment = new CashPayment();
        } else if (paymentChoice == 2) {
            payment = new UpiPayment();
        } else {
            payment = new CardPayment();
        }

        payment.processPayment(totalAmount);

        int saleId = salesDAO.getNextSaleId();
        Date saleDate = new Date(System.currentTimeMillis());
        Sale sale = new Sale(saleId, cart.getSelectedCustomer().getCustomerId(), saleDate, totalAmount, payment.getPaymentMode());

        if (salesDAO.checkoutTransaction(sale, cart.getItems())) {
            productService.syncFromDatabase();
            syncSales();
            printReceipt(sale, cart.getSelectedCustomer(), cart.getItems());
            cart.clear();
        } else {
            System.out.println("Checkout aborted due to error.");
        }
    }

    private void printReceipt(Sale sale, Customer customer, List<CartItem> items) {
        System.out.println("\n==================== PURCHASE RECEIPT ====================");
        System.out.println("Sale ID      : " + sale.getSaleId());
        System.out.println("Date         : " + sale.getSaleDate());
        System.out.println("Customer     : " + customer.getCustomerName() + " (" + customer.getPhone() + ")");
        System.out.println("Payment Mode : " + sale.getPaymentMode());
        System.out.println("----------------------------------------------------------");
        for (CartItem item : items) {
            System.out.println(
                item.getProduct().getProductName() +
                " | Qty: " + item.getQuantity() +
                " x Rs." + item.getProduct().getPrice() +
                " = Rs." + String.format("%.2f", item.getSubtotal())
            );
        }
        System.out.println("----------------------------------------------------------");
        System.out.println("TOTAL PAID   : Rs." + String.format("%.2f", sale.getTotalAmount()));
        System.out.println("==========================================================\n");
    }

    public void displayAllSales() {
        syncSales();
        if (salesMap.isEmpty()) {
            System.out.println("No sales records found.");
            return;
        }
        for (Sale s : salesMap.values()) {
            printSale(s);
        }
    }

    public void searchSaleById(int saleId) {
        Sale s = salesMap.get(saleId);
        if (s == null) {
            s = salesDAO.searchSaleById(saleId);
        }
        if (s != null) {
            printSale(s);
            List<SaleItem> items = salesDAO.getSaleItemsBySaleId(saleId);
            for (SaleItem si : items) {
                System.out.println("   -> Product ID: " + si.getProductId() + " | Qty: " + si.getQuantity() + " | Price: Rs." + si.getPrice() + " | Subtotal: Rs." + si.getSubtotal());
            }
        } else {
            System.out.println("Sale ID not found.");
        }
    }

    public void displayCustomerHistory(int customerId) {
        List<Sale> list = salesDAO.getSalesByCustomer(customerId);
        if (list.isEmpty()) {
            System.out.println("No purchases found for Customer ID: " + customerId);
            return;
        }
        for (Sale s : list) {
            printSale(s);
        }
    }

    public void displaySalesByPaymentMode(String mode) {
        boolean found = false;
        for (Sale s : salesMap.values()) {
            if (s.getPaymentMode().equalsIgnoreCase(mode)) {
                printSale(s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No sales found for payment mode: " + mode);
        }
    }

    public void displaySalesSummaryStats() {
        syncSales();
        if (salesMap.isEmpty()) {
            System.out.println("No sales data.");
            return;
        }
        double totalRevenue = 0.0;
        Sale highestSale = null;
        for (Sale s : salesMap.values()) {
            totalRevenue += s.getTotalAmount();
            if (highestSale == null || s.getTotalAmount() > highestSale.getTotalAmount()) {
                highestSale = s;
            }
        }
        double avgSale = totalRevenue / salesMap.size();
        System.out.println("Total Transactions : " + salesMap.size());
        System.out.println("Total Revenue      : Rs." + String.format("%.2f", totalRevenue));
        System.out.println("Average Sale Value : Rs." + String.format("%.2f", avgSale));
        if (highestSale != null) {
            System.out.println("Highest Value Sale : Sale ID " + highestSale.getSaleId() + " (Rs." + String.format("%.2f", highestSale.getTotalAmount()) + ")");
        }
    }

    public LinkedHashMap<Integer, Sale> getSalesMap() {
        syncSales();
        return salesMap;
    }

    private void printSale(Sale s) {
        System.out.println(
            "Sale ID: " + s.getSaleId() +
            " | Customer ID: " + s.getCustomerId() +
            " | Date: " + s.getSaleDate() +
            " | Amount: Rs." + String.format("%.2f", s.getTotalAmount()) +
            " | Mode: " + s.getPaymentMode()
        );
    }
}