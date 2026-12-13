package com.example.vehicleregistration.service.Implementation;

import com.example.vehicleregistration.customer.Customer_master;
import com.example.vehicleregistration.repository.CustomerRepository;
import com.example.vehicleregistration.service.CustomerService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer_master createCustomer(Customer_master customer) {
        customer.setId(null);
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer_master> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer_master getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    @Override
    public Customer_master updateCustomer(Long id, Customer_master customer) {
        Customer_master existingCustomer = getCustomerById(id);
        existingCustomer.setName(customer.getName());
        existingCustomer.setPhoneNumber(customer.getPhoneNumber());
        existingCustomer.setAddress(customer.getAddress());
        return customerRepository.save(existingCustomer);
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.delete(getCustomerById(id));
    }
}
