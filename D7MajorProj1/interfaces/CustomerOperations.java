package interfaces;

import model.Customer;
import java.util.*;

public interface CustomerOperations {
    boolean registerCustomer(Customer customer);
    ArrayList<Customer> viewCustomers();
    Customer searchCustomerById(int customerId);
    Customer searchCustomerByPhone(String phone);
    boolean updateCustomer(Customer customer);
    boolean deleteCustomer(int customerId);
}