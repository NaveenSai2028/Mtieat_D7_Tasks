package service;

import dao.InventoryDAO;
import dao.ProductDAO;
import model.Product;
import model.StockHistory;
import java.util.*;

public class ProductService {
    private ProductDAO productDAO = new ProductDAO();
    private InventoryDAO inventoryDAO = new InventoryDAO();

    private ArrayList<Product> productList = new ArrayList<>();
    private HashMap<Integer, Product> productMap = new HashMap<>();
    private HashSet<String> categories = new HashSet<>();
    private TreeSet<Double> sortedPrices = new TreeSet<>();
    private TreeMap<Integer, Integer> stockMap = new TreeMap<>();
    private LinkedHashSet<Integer> recentlyViewedIds = new LinkedHashSet<>();

    public ProductService() {
        syncFromDatabase();
    }

    public void syncFromDatabase() {
        productList = productDAO.viewProducts();
        productMap.clear();
        categories.clear();
        sortedPrices.clear();
        stockMap.clear();

        for (Product p : productList) {
            productMap.put(p.getProductId(), p);
            categories.add(p.getCategory());
            sortedPrices.add(p.getPrice());
            stockMap.put(p.getProductId(), p.getStockQuantity());
        }
    }

    public void addProduct(Product p) {
        if (p.getPrice() <= 0 || p.getStockQuantity() < 0) {
            System.out.println("Invalid price or stock quantity.");
            return;
        }
        if (productDAO.addProduct(p)) {
            syncFromDatabase();
            System.out.println("Product added successfully and collections synchronized!");
        }
    }

    public void viewAllProducts() {
        if (productList.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        for (Product p : productList) {
            printProduct(p);
        }
    }

    public Product searchProductById(int productId) {
        Product p = productMap.get(productId);
        if (p != null) {
            recentlyViewedIds.remove(productId);
            recentlyViewedIds.add(productId);
        }
        return p;
    }

    public void displayRecentlyViewed() {
        if (recentlyViewedIds.isEmpty()) {
            System.out.println("No products viewed yet.");
            return;
        }
        System.out.println("Recently Viewed Product IDs (LinkedHashSet): " + recentlyViewedIds);
    }

    public void searchByCategory(String category) {
        boolean found = false;
        for (Product p : productList) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                printProduct(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found in category: " + category);
        }
    }

    public void updatePrice(int productId, double newPrice) {
        if (newPrice <= 0) {
            System.out.println("Price must be greater than zero.");
            return;
        }
        if (productDAO.updateProductPrice(productId, newPrice)) {
            syncFromDatabase();
            System.out.println("Product price updated and collections synchronized!");
        } else {
            System.out.println("Product ID not found.");
        }
    }

    public void updateStock(int productId, int newStock) {
        if (newStock < 0) {
            System.out.println("Stock cannot be negative.");
            return;
        }
        if (productDAO.updateProductStock(productId, newStock)) {
            syncFromDatabase();
            System.out.println("Stock updated and collections synchronized!");
        } else {
            System.out.println("Product ID not found.");
        }
    }

    public void addNewStock(int productId, int addedQty) {
        if (addedQty <= 0) {
            System.out.println("Quantity to add must be positive.");
            return;
        }
        if (inventoryDAO.addStock(productId, addedQty)) {
            syncFromDatabase();
            System.out.println("Stock added and history recorded!");
        }
    }

    public void deleteProduct(int productId) {
        if (productDAO.deleteProduct(productId)) {
            recentlyViewedIds.remove(productId);
            syncFromDatabase();
            System.out.println("Product deleted and collections synchronized!");
        }
    }

    public void displayLowStockProducts() {
        boolean found = false;
        for (Product p : productList) {
            if (p.getStockQuantity() < 10) {
                printProduct(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No low-stock products (all have stock >= 10).");
        }
    }

    public void displayProductsSortedByPrice() {
        ArrayList<Product> sorted = new ArrayList<>(productList);
        sorted.sort(Comparator.comparingDouble(Product::getPrice));
        for (Product p : sorted) {
            printProduct(p);
        }
        System.out.println("Unique Sorted Prices (TreeSet): " + sortedPrices);
    }

    public void displayUniqueCategories() {
        System.out.println("Unique Categories (HashSet): " + categories);
    }

    public void displayStockTreeMap() {
        System.out.println("Product Stock Levels (TreeMap<ProductID, Stock>):");
        for (Map.Entry<Integer, Integer> entry : stockMap.entrySet()) {
            Product p = productMap.get(entry.getKey());
            String name = (p != null) ? p.getProductName() : "Unknown";
            System.out.println("Product ID: " + entry.getKey() + " (" + name + ") -> Stock: " + entry.getValue());
        }
    }

    public void displayStockHistory() {
        List<StockHistory> history = inventoryDAO.getStockHistory();
        if (history.isEmpty()) {
            System.out.println("No stock history available.");
            return;
        }
        for (StockHistory sh : history) {
            System.out.println(
                "History ID: " + sh.getHistoryId() +
                " | Product ID: " + sh.getProductId() +
                " | Type: " + sh.getChangeType() +
                " | Qty: " + sh.getQuantity() +
                " | Date: " + sh.getChangeDate()
            );
        }
    }

    public ArrayList<Product> getProductList() {
        return productList;
    }

    public HashMap<Integer, Product> getProductMap() {
        return productMap;
    }

    public void printProduct(Product p) {
        System.out.println(
            "ID: " + p.getProductId() +
            " | Name: " + p.getProductName() +
            " | Category: " + p.getCategory() +
            " | Price: Rs." + p.getPrice() +
            " | Stock: " + p.getStockQuantity() +
            " | Supplier: " + p.getSupplier()
        );
    }
}