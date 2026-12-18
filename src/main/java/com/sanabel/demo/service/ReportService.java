package com.sanabel.demo.service;

import java.time.LocalDate;
import java.util.Map;

public interface ReportService {

    public Map<String, Object> getDailyReport(LocalDate date);

    public Map<String, Object> getMonthlyReport(Integer year, Integer month);

    public Map<String, Object> getTotalSalesReport();

}