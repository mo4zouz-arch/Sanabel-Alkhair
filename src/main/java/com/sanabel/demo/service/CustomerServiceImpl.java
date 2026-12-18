package com.sanabel.demo.service;

import com.sanabel.demo.model.Customer;
import com.sanabel.demo.model.Sale;
import com.sanabel.demo.repository.CustomerRepository;
import com.sanabel.demo.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private SaleRepository saleRepository;

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).get();
    }

    @Override
    public Customer updateCustomer(Long id, Customer updatedCustomer) {
        Customer oldCustomer = customerRepository.findById(id).get();

        oldCustomer.setName(updatedCustomer.getName());
        oldCustomer.setPhone(updatedCustomer.getPhone());

        return customerRepository.save(oldCustomer);
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    @Override
    public List<Customer> searchCustomers(String query) {
        return customerRepository.findByNameContainingIgnoreCaseOrPhoneContaining(query, query);
    }

    @Override
    public List<Sale> getCustomerPurchaseHistory(Long customerId) {
        return saleRepository.findByCustomerIdOrderBySaleDateDesc(customerId);
    }
}