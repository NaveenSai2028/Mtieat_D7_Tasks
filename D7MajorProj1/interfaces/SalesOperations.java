package interfaces;

import model.*;
import java.util.*;

public interface SalesOperations {
    boolean checkoutTransaction(Sale sale, List<CartItem> items);
    LinkedHashMap<Integer, Sale> viewAllSales();
    Sale searchSaleById(int saleId);
    List<Sale> getSalesByCustomer(int customerId);
    List<SaleItem> getSaleItemsBySaleId(int saleId);
    int getNextSaleId();
}