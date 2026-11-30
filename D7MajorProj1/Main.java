import model.*;
import service.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select Role: 1. Admin  2. Store Employee");
        int roleChoice = scanner.nextInt();
        scanner.nextLine();

        User currentUser;
        if (roleChoice == 1) {
            currentUser = new Admin(1, "Naveen");
        } else {
            currentUser = new StoreEmployee(2, "Likhith");
        }
        currentUser.displayRole();

        ProductService productService = new ProductService();
        CustomerService customerService = new CustomerService();
        CartService cartService = new CartService();
        BillingService billingService = new BillingService();
        ReportService reportService = new ReportService();

        int choice;
        do {
            System.out.println("\n================================================");
            System.out.println("SMART RETAIL STORE MANAGEMENT SYSTEM");
            System.out.println("================================================");
            System.out.println("1. Product Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Shopping Cart");
            System.out.println("4. Generate Bill (Checkout)");
            System.out.println("5. Inventory Management");
            System.out.println("6. Sales History");
            System.out.println("7. Business Reports");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    productMenu(scanner, productService);
                    break;
                case 2:
                    customerMenu(scanner, customerService);
                    break;
                case 3:
                    cartMenu(scanner, productService, customerService, cartService, billingService);
                    break;
                case 4:
                    checkoutFlow(scanner, cartService, productService, billingService);
                    break;
                case 5:
                    inventoryMenu(scanner, productService);
                    break;
                case 6:
                    salesHistoryMenu(scanner, billingService);
                    break;
                case 7:
                    reportsMenu(scanner, productService, customerService, billingService, reportService);
                    break;
                case 8:
                    System.out.println("Exiting Smart Retail Store Management System...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 8);

        scanner.close();
    }

    private static void productMenu(Scanner scanner, ProductService productService) {
        int ch;
        do {
            System.out.println("\n========== PRODUCT MANAGEMENT ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Display Products by Category");
            System.out.println("7. Display Low Stock Products");
            System.out.println("8. Display Products Sorted by Price");
            System.out.println("9. Display Unique Categories & Recently Viewed");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter Choice: ");
            ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Product ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Product Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Category: ");
                    String cat = scanner.nextLine();
                    System.out.print("Price: ");
                    double price = scanner.nextDouble();
                    System.out.print("Stock Quantity: ");
                    int stock = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Supplier: ");
                    String supplier = scanner.nextLine();
                    productService.addProduct(new Product(id, name, cat, price, stock, supplier));
                    break;
                case 2:
                    productService.viewAllProducts();
                    break;
                case 3:
                    System.out.print("Enter Product ID: ");
                    int sId = scanner.nextInt();
                    scanner.nextLine();
                    Product found = productService.searchProductById(sId);
                    if (found != null) {
                        productService.printProduct(found);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter Product ID: ");
                    int uId = scanner.nextInt();
                    System.out.println("1. Update Price  2. Update Stock");
                    int uOpt = scanner.nextInt();
                    if (uOpt == 1) {
                        System.out.print("Enter New Price: ");
                        double newPrice = scanner.nextDouble();
                        productService.updatePrice(uId, newPrice);
                    } else {
                        System.out.print("Enter New Stock: ");
                        int newStock = scanner.nextInt();
                        productService.updateStock(uId, newStock);
                    }
                    scanner.nextLine();
                    break;
                case 5:
                    System.out.print("Enter Product ID to delete: ");
                    int dId = scanner.nextInt();
                    scanner.nextLine();
                    productService.deleteProduct(dId);
                    break;
                case 6:
                    System.out.print("Enter Category: ");
                    String searchCat = scanner.nextLine();
                    productService.searchByCategory(searchCat);
                    break;
                case 7:
                    productService.displayLowStockProducts();
                    break;
                case 8:
                    productService.displayProductsSortedByPrice();
                    break;
                case 9:
                    productService.displayUniqueCategories();
                    productService.displayRecentlyViewed();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (ch != 0);
    }

    private static void customerMenu(Scanner scanner, CustomerService customerService) {
        int ch;
        do {
            System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
            System.out.println("1. Register Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Search Customer by ID");
            System.out.println("4. Search Customer by Phone");
            System.out.println("5. Update Customer Details");
            System.out.println("6. Delete Customer");
            System.out.println("7. Display Customers by City");
            System.out.println("8. Display Total Customers");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter Choice: ");
            ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Customer ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Phone: ");
                    String phone = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("City: ");
                    String city = scanner.nextLine();
                    customerService.registerCustomer(new Customer(id, name, phone, email, city));
                    break;
                case 2:
                    customerService.viewAllCustomers();
                    break;
                case 3:
                    System.out.print("Enter Customer ID: ");
                    int sId = scanner.nextInt();
                    scanner.nextLine();
                    Customer c1 = customerService.searchById(sId);
                    if (c1 != null) customerService.printCustomer(c1);
                    else System.out.println("Customer not found.");
                    break;
                case 4:
                    System.out.print("Enter Phone Number: ");
                    String sPhone = scanner.nextLine();
                    Customer c2 = customerService.searchByPhone(sPhone);
                    if (c2 != null) customerService.printCustomer(c2);
                    else System.out.println("Customer not found.");
                    break;
                case 5:
                    System.out.print("Enter Customer ID to update: ");
                    int uId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Name: ");
                    String nName = scanner.nextLine();
                    System.out.print("New Phone: ");
                    String nPhone = scanner.nextLine();
                    System.out.print("New Email: ");
                    String nEmail = scanner.nextLine();
                    System.out.print("New City: ");
                    String nCity = scanner.nextLine();
                    customerService.updateCustomer(new Customer(uId, nName, nPhone, nEmail, nCity));
                    break;
                case 6:
                    System.out.print("Enter Customer ID to delete: ");
                    int dId = scanner.nextInt();
                    scanner.nextLine();
                    customerService.deleteCustomer(dId);
                    break;
                case 7:
                    System.out.print("Enter City: ");
                    String citySearch = scanner.nextLine();
                    customerService.displayCustomersByCity(citySearch);
                    break;
                case 8:
                    customerService.displayTotalCustomers();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (ch != 0);
    }

    private static void cartMenu(Scanner scanner, ProductService productService, CustomerService customerService, CartService cartService, BillingService billingService) {
        int ch;
        do {
            System.out.println("\n========== SHOPPING CART ==========");
            System.out.println("1. Select Customer");
            System.out.println("2. View Products");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Update Cart Quantity");
            System.out.println("6. Remove Cart Item");
            System.out.println("7. Calculate Total");
            System.out.println("8. Checkout");
            System.out.println("9. Back to Main Menu");
            System.out.print("Enter Choice: ");
            ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    int custId = scanner.nextInt();
                    scanner.nextLine();
                    Customer cust = customerService.searchById(custId);
                    if (cust != null) {
                        cartService.selectCustomer(cust);
                    } else {
                        System.out.println("Customer not found.");
                    }
                    break;
                case 2:
                    productService.viewAllProducts();
                    break;
                case 3:
                    System.out.print("Enter Product ID: ");
                    int prodId = scanner.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = scanner.nextInt();
                    scanner.nextLine();
                    Product prod = productService.searchProductById(prodId);
                    if (prod != null) {
                        cartService.addProductToCart(prod, qty);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;
                case 4:
                    cartService.viewCart();
                    break;
                case 5:
                    System.out.print("Enter Product ID in Cart: ");
                    int uProdId = scanner.nextInt();
                    System.out.print("Enter New Quantity: ");
                    int nQty = scanner.nextInt();
                    scanner.nextLine();
                    cartService.updateCartQuantity(uProdId, nQty);
                    break;
                case 6:
                    System.out.print("Enter Product ID to remove: ");
                    int rProdId = scanner.nextInt();
                    scanner.nextLine();
                    cartService.removeCartItem(rProdId);
                    break;
                case 7:
                    System.out.println("Current Cart Total: Rs." + String.format("%.2f", cartService.calculateTotal()));
                    break;
                case 8:
                    checkoutFlow(scanner, cartService, productService, billingService);
                    break;
                case 9:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (ch != 9);
    }

    private static void checkoutFlow(Scanner scanner, CartService cartService, ProductService productService, BillingService billingService) {
        cartService.viewCart();
        if (cartService.getCart().getItems().isEmpty() || cartService.getSelectedCustomer() == null) {
            System.out.println("Ensure customer is selected and cart is not empty.");
            return;
        }
        System.out.println("Select Payment Mode: 1. Cash  2. UPI  3. Card");
        int payChoice = scanner.nextInt();
        scanner.nextLine();
        billingService.checkout(cartService, productService, payChoice);
    }

    private static void inventoryMenu(Scanner scanner, ProductService productService) {
        int ch;
        do {
            System.out.println("\n========== INVENTORY MANAGEMENT ==========");
            System.out.println("1. Display All Available Products");
            System.out.println("2. Add New Stock for Product");
            System.out.println("3. Display Low-Stock Products");
            System.out.println("4. Search Products by Category");
            System.out.println("5. Display Stock Quantities (TreeMap)");
            System.out.println("6. Display Stock Change History");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter Choice: ");
            ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {
                case 1:
                    productService.viewAllProducts();
                    break;
                case 2:
                    System.out.print("Enter Product ID: ");
                    int pId = scanner.nextInt();
                    System.out.print("Enter Quantity to Add: ");
                    int qty = scanner.nextInt();
                    scanner.nextLine();
                    productService.addNewStock(pId, qty);
                    break;
                case 3:
                    productService.displayLowStockProducts();
                    break;
                case 4:
                    System.out.print("Enter Category: ");
                    String cat = scanner.nextLine();
                    productService.searchByCategory(cat);
                    break;
                case 5:
                    productService.displayStockTreeMap();
                    break;
                case 6:
                    productService.displayStockHistory();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (ch != 0);
    }

    private static void salesHistoryMenu(Scanner scanner, BillingService billingService) {
        int ch;
        do {
            System.out.println("\n========== SALES HISTORY ==========");
            System.out.println("1. Display All Sales (LinkedHashMap)");
            System.out.println("2. Search Sale by ID (with Sale Items)");
            System.out.println("3. Display Customer Purchase History");
            System.out.println("4. Display Sales by Payment Mode");
            System.out.println("5. Revenue & Sales Statistics");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter Choice: ");
            ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {
                case 1:
                    billingService.displayAllSales();
                    break;
                case 2:
                    System.out.print("Enter Sale ID: ");
                    int sId = scanner.nextInt();
                    scanner.nextLine();
                    billingService.searchSaleById(sId);
                    break;
                case 3:
                    System.out.print("Enter Customer ID: ");
                    int cId = scanner.nextInt();
                    scanner.nextLine();
                    billingService.displayCustomerHistory(cId);
                    break;
                case 4:
                    System.out.print("Enter Payment Mode (Cash/UPI/Card): ");
                    String mode = scanner.nextLine();
                    billingService.displaySalesByPaymentMode(mode);
                    break;
                case 5:
                    billingService.displaySalesSummaryStats();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (ch != 0);
    }

    private static void reportsMenu(Scanner scanner, ProductService productService, CustomerService customerService, BillingService billingService, ReportService reportService) {
        int ch;
        do {
            System.out.println("\n========== BUSINESS REPORTS ==========");
            System.out.println("1. Total Inventory Report");
            System.out.println("2. Low Stock Report");
            System.out.println("3. Category Report");
            System.out.println("4. Revenue Report");
            System.out.println("5. Product Sales & Best Sellers Report");
            System.out.println("6. Customer Purchase Report");
            System.out.println("7. Payment Mode Report");
            System.out.println("8. Recent Transactions Report");
            System.out.println("9. Stock History Report");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter Choice: ");
            ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {
                case 1:
                    reportService.generateTotalInventoryReport(productService);
                    break;
                case 2:
                    reportService.generateLowStockReport(productService);
                    break;
                case 3:
                    reportService.generateCategoryReport(productService);
                    break;
                case 4:
                    reportService.generateRevenueReport(billingService);
                    break;
                case 5:
                    reportService.generateProductSalesAndBestSellersReport(productService);
                    break;
                case 6:
                    System.out.print("Enter Customer ID: ");
                    int cId = scanner.nextInt();
                    scanner.nextLine();
                    reportService.generateCustomerReport(customerService, billingService, cId);
                    break;
                case 7:
                    reportService.generatePaymentReport(billingService);
                    break;
                case 8:
                    reportService.generateRecentTransactionsReport(billingService);
                    break;
                case 9:
                    reportService.generateStockHistoryReport(productService);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (ch != 0);
    }
}