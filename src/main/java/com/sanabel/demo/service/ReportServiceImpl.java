package com.sanabel.demo.service;

import com.sanabel.demo.model.Sale;
import com.sanabel.demo.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private SaleRepository saleRepository;

    @Override
    public Map<String, Object> getDailyReport(LocalDate date) {

        if (date == null) {
            date = LocalDate.now();
        }

        List<Sale> sales = saleRepository.findAll();

        BigDecimal totalSales = BigDecimal.ZERO;
        int salesCount = 0;

        for (Sale sale : sales) {
            if (sale.getSaleDate().toLocalDate().equals(date)) {
                totalSales = totalSales.add(sale.getTotalPrice());
                salesCount++;
            }
        }

        Map<String, Object> report = new HashMap<>();

        report.put("date", date);
        report.put("totalSales", totalSales);
        report.put("salesCount", salesCount);

        return report;
    }

    @Override
    public Map<String, Object> getMonthlyReport(Integer year, Integer month) {

        if (year == null) {
            year = LocalDate.now().getYear();
        }

        if (month == null) {
            month = LocalDate.now().getMonthValue();
        }

        List<Sale> sales = saleRepository.findAll();

        BigDecimal totalSales = BigDecimal.ZERO;
        int salesCount = 0;

        for (Sale sale : sales) {
            if (sale.getSaleDate().getYear() == year &&
                    sale.getSaleDate().getMonthValue() == month) {

                totalSales = totalSales.add(sale.getTotalPrice());
                salesCount++;
            }
        }

        Map<String, Object> report = new HashMap<>();

        report.put("year", year);
        report.put("month", month);
        report.put("totalSales", totalSales);
        report.put("salesCount", salesCount);

        return report;
    }

    @Override
    public Map<String, Object> getTotalSalesReport() {

        List<Sale> sales = saleRepository.findAll();

        BigDecimal totalSales = BigDecimal.ZERO;

        for (Sale sale : sales) {
            totalSales = totalSales.add(sale.getTotalPrice());
        }

        Map<String, Object> report = new HashMap<>();

        report.put("totalSales", totalSales);
        report.put("salesCount", sales.size());

        return report;
    }
}