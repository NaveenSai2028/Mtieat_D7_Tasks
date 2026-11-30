package interfaces;

import model.Product;
import java.util.*;

public interface ProductOperations {
    boolean addProduct(Product product);
    ArrayList<Product> viewProducts();
    Product searchProduct(int productId);
    boolean updateProductPrice(int productId, double newPrice);
    boolean updateProductStock(int productId, int newStock);
    boolean deleteProduct(int productId);
}