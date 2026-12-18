package com.sanabel.demo.service;

import com.sanabel.demo.model.Sale;
import com.sanabel.demo.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaleServiceImpl implements SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Override
    public Sale addSale(Sale sale) {
        return saleRepository.save(sale);
    }

    @Override
    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    @Override
    public Sale getSaleById(Long id) {
        return saleRepository.findById(id).get();
    }

    @Override
    public Sale updateSale(Long id, Sale updatedSale) {
        Sale oldSale = saleRepository.findById(id).get();

        oldSale.setSaleDate(updatedSale.getSaleDate());
        oldSale.setTotalPrice(updatedSale.getTotalPrice());
        oldSale.setCustomer(updatedSale.getCustomer());
        oldSale.setSaleItems(updatedSale.getSaleItems());

        return saleRepository.save(oldSale);
    }

    @Override
    public void deleteSale(Long id) {
        saleRepository.deleteById(id);
    }
}