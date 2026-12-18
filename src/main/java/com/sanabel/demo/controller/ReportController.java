package com.sanabel.demo.controller;

import com.sanabel.demo.service.ReportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/daily")
    public Map<String, Object> getDailyReport(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return reportService.getDailyReport(date);
    }

    @GetMapping("/monthly")
    public Map<String, Object> getMonthlyReport(
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month) {

        return reportService.getMonthlyReport(year, month);
    }

    @GetMapping("/total")
    public Map<String, Object> getTotalSalesReport() {

        return reportService.getTotalSalesReport();
    }
}
