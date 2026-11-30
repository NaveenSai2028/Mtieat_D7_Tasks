package model;

import java.util.*;

public class ShoppingCart {
    private Customer selectedCustomer;
    private LinkedList<CartItem> items = new LinkedList<>();

    public Customer getSelectedCustomer() {
        return selectedCustomer;
    }

    public void setSelectedCustomer(Customer selectedCustomer) {
        this.selectedCustomer = selectedCustomer;
    }

    public void addItem(CartItem item) {
        for (CartItem existing : items) {
            if (existing.getProduct().getProductId() == item.getProduct().getProductId()) {
                existing.setQuantity(existing.getQuantity() + item.getQuantity());
                return;
            }
        }
        items.add(item);
    }

    public LinkedList<CartItem> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }
}