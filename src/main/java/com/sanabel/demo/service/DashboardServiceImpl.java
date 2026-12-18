package com.sanabel.demo.service;

import com.sanabel.demo.repository.ProductRepository;
import com.sanabel.demo.repository.CustomerRepository;
import com.sanabel.demo.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.HashMap;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private SaleRepository saleRepository;

    @Override
    public Map<String, Object> getDashboardData() {

        Map<String, Object> data = new HashMap<>();

        data.put("productsCount", productRepository.count());
        data.put("customersCount", customerRepository.count());
        data.put("salesCount", saleRepository.count());

        return data;
    }
}