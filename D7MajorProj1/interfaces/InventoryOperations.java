package interfaces;

import model.StockHistory;
import java.util.*;

public interface InventoryOperations {
    boolean addStock(int productId, int addedQuantity);
    List<StockHistory> getStockHistory();
}