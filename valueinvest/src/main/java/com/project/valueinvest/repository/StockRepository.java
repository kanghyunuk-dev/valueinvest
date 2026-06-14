package com.project.valueinvest.repository;

import com.project.valueinvest.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {
    List<Stock> findByStockNameContaining(String keyword);
    Optional<Stock> findByStockCode(String stockCode);
}
