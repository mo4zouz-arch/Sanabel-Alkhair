package com.sanabel.demo.service;

import com.sanabel.demo.model.Product;

import java.util.List;

public interface ProductService {

    public Product addProduct(Product product);

    public List<Product> getAllProducts();

    public Product getProductById(Long id);

    public Product updateProduct(Long id, Product product);

    public void deleteProduct(Long id);
}