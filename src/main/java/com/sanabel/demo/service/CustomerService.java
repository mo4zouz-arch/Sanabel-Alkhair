package com.sanabel.demo.service;

import com.sanabel.demo.model.Customer;
import com.sanabel.demo.model.Sale;

import java.util.List;

public interface CustomerService {

    public Customer addCustomer(Customer customer);

    public List<Customer> getAllCustomers();

    public Customer getCustomerById(Long id);

    public Customer updateCustomer(Long id, Customer customer);

    public void deleteCustomer(Long id);

    public List<Customer> searchCustomers(String query);

    public List<Sale> getCustomerPurchaseHistory(Long customerId);
}