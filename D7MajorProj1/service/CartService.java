package service;

import model.*;

public class CartService {
    private ShoppingCart cart = new ShoppingCart();

    public void selectCustomer(Customer customer) {
        cart.setSelectedCustomer(customer);
        System.out.println("Selected Customer: " + customer.getCustomerName() + " (ID: " + customer.getCustomerId() + ")");
    }

    public Customer getSelectedCustomer() {
        return cart.getSelectedCustomer();
    }

    public void addProductToCart(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        int currentInCart = 0;
        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getProductId() == product.getProductId()) {
                currentInCart = item.getQuantity();
                break;
            }
        }
        if (currentInCart + quantity > product.getStockQuantity()) {
            System.out.println("Insufficient stock! Available: " + product.getStockQuantity());
            return;
        }
        cart.addItem(new CartItem(product, quantity));
        System.out.println("Added " + quantity + " x " + product.getProductName() + " to cart.");
    }

    public void updateCartQuantity(int productId, int newQuantity) {
        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getProductId() == productId) {
                if (newQuantity <= 0) {
                    cart.getItems().remove(item);
                    System.out.println("Item removed from cart.");
                    return;
                }
                if (newQuantity > item.getProduct().getStockQuantity()) {
                    System.out.println("Insufficient stock! Max available: " + item.getProduct().getStockQuantity());
                    return;
                }
                item.setQuantity(newQuantity);
                System.out.println("Cart quantity updated.");
                return;
            }
        }
        System.out.println("Product not found in cart.");
    }

    public void removeCartItem(int productId) {
        boolean removed = cart.getItems().removeIf(item -> item.getProduct().getProductId() == productId);
        if (removed) {
            System.out.println("Item removed from cart.");
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    public void viewCart() {
        if (cart.getSelectedCustomer() != null) {
            System.out.println("Customer: " + cart.getSelectedCustomer().getCustomerName());
        } else {
            System.out.println("Customer: Not Selected");
        }
        if (cart.getItems().isEmpty()) {
            System.out.println("Shopping cart is empty.");
            return;
        }
        System.out.println("------------------------------------------------------------------");
        for (CartItem item : cart.getItems()) {
            System.out.println(
                "ID: " + item.getProduct().getProductId() +
                " | Product: " + item.getProduct().getProductName() +
                " | Price: Rs." + item.getProduct().getPrice() +
                " | Qty: " + item.getQuantity() +
                " | Subtotal: Rs." + String.format("%.2f", item.getSubtotal())
            );
        }
        System.out.println("------------------------------------------------------------------");
        System.out.println("Total Cart Value: Rs." + String.format("%.2f", calculateTotal()));
    }

    public double calculateTotal() {
        double total = 0.0;
        for (CartItem item : cart.getItems()) {
            total += item.getSubtotal();
        }
        return total;
    }

    public ShoppingCart getCart() {
        return cart;
    }
}