package com.sanabel.demo.controller;

import com.sanabel.demo.model.Sale;
import com.sanabel.demo.service.SaleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin(origins = "*")
public class SaleController {

    @Autowired
    private SaleService saleService;

    @PostMapping
    public ResponseEntity<Sale> addSale(@RequestBody Sale sale) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(saleService.addSale(sale));
    }

    @GetMapping
    public List<Sale> getAllSales() {

        return saleService.getAllSales();
    }

    @GetMapping("/{id}")
    public Sale getSaleById(@PathVariable Long id) {

        return saleService.getSaleById(id);
    }
}
