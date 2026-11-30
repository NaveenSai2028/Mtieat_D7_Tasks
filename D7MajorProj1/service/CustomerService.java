package service;

import dao.CustomerDAO;
import model.Customer;
import java.util.*;

public class CustomerService {
    private CustomerDAO customerDAO = new CustomerDAO();
    private ArrayList<Customer> customerList = new ArrayList<>();

    public CustomerService() {
        syncFromDatabase();
    }

    public void syncFromDatabase() {
        customerList = customerDAO.viewCustomers();
    }

    public void registerCustomer(Customer c) {
        if (customerDAO.registerCustomer(c)) {
            syncFromDatabase();
            System.out.println("Customer registered successfully!");
        }
    }

    public void viewAllCustomers() {
        if (customerList.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        for (Customer c : customerList) {
            printCustomer(c);
        }
        System.out.println("Total Customers: " + customerList.size());
    }

    public Customer searchById(int id) {
        for (Customer c : customerList) {
            if (c.getCustomerId() == id) {
                return c;
            }
        }
        return customerDAO.searchCustomerById(id);
    }

    public Customer searchByPhone(String phone) {
        for (Customer c : customerList) {
            if (c.getPhone().equals(phone)) {
                return c;
            }
        }
        return customerDAO.searchCustomerByPhone(phone);
    }

    public void updateCustomer(Customer c) {
        if (customerDAO.updateCustomer(c)) {
            syncFromDatabase();
            System.out.println("Customer updated successfully!");
        } else {
            System.out.println("Customer ID not found.");
        }
    }

    public void deleteCustomer(int id) {
        if (customerDAO.deleteCustomer(id)) {
            syncFromDatabase();
            System.out.println("Customer deleted successfully!");
        }
    }

    public void displayCustomersByCity(String city) {
        boolean found = false;
        for (Customer c : customerList) {
            if (c.getCity().equalsIgnoreCase(city)) {
                printCustomer(c);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No customers found in city: " + city);
        }
    }

    public void displayTotalCustomers() {
        System.out.println("Total Registered Customers: " + customerList.size());
    }

    public void printCustomer(Customer c) {
        System.out.println(
            "ID: " + c.getCustomerId() +
            " | Name: " + c.getCustomerName() +
            " | Phone: " + c.getPhone() +
            " | Email: " + c.getEmail() +
            " | City: " + c.getCity()
        );
    }
}