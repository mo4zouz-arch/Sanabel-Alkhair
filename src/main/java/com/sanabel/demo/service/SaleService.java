package com.sanabel.demo.service;

import com.sanabel.demo.model.Sale;

import java.util.List;

public interface SaleService {

    public Sale addSale(Sale sale);

    public List<Sale> getAllSales();

    public Sale getSaleById(Long id);

    public Sale updateSale(Long id, Sale sale);

    public void deleteSale(Long id);
}