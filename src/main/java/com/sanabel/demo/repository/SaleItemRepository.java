package com.sanabel.demo.repository;

import com.sanabel.demo.model.SaleItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {
}