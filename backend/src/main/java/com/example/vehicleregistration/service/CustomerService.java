package com.example.vehicleregistration.service;

import com.example.vehicleregistration.customer.Customer_master;
import java.util.List;

public interface CustomerService {
    Customer_master createCustomer(Customer_master customer);
    List<Customer_master> getAllCustomers();
    Customer_master getCustomerById(Long id);
    Customer_master updateCustomer(Long id, Customer_master customer);
    void deleteCustomer(Long id);
}
