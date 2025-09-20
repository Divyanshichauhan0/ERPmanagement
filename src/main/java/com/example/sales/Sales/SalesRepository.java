package com.example.sales.Sales;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface SalesRepository extends JpaRepository<Sales, Long> {
    
    // Find by customer name
    Page<Sales> findByCustomerNameContainingIgnoreCase(String customerName, Pageable pageable);
    
    // Find by product
    Page<Sales> findByProductContainingIgnoreCase(String product, Pageable pageable);
    
    // Find by sales person
    Page<Sales> findBySalesPersonContainingIgnoreCase(String salesPerson, Pageable pageable);
    
    // Find by status
    Page<Sales> findByStatus(String status, Pageable pageable);
    
    // Find by date range
    Page<Sales> findBySaleDateBetween(LocalDate startDate, LocalDate endDate, Pageable pageable);
    
    // Combined search
    Page<Sales> findByCustomerNameContainingIgnoreCaseAndProductContainingIgnoreCase(String customerName, String product, Pageable pageable);
    
    // Find by customer and status
    Page<Sales> findByCustomerNameContainingIgnoreCaseAndStatus(String customerName, String status, Pageable pageable);
    
    // Count by status
    long countByStatus(String status);
    
    // Get total sales amount
    @Query("SELECT SUM(s.totalAmount) FROM Sales s WHERE s.status = 'Completed'")
    Double getTotalSalesAmount();
    
    // Get sales statistics by status
    @Query("SELECT s.status, COUNT(s) FROM Sales s GROUP BY s.status")
    List<Object[]> getStatusStatistics();
    
    // Get sales statistics by product
    @Query("SELECT s.product, COUNT(s), SUM(s.totalAmount) FROM Sales s WHERE s.status = 'Completed' GROUP BY s.product")
    List<Object[]> getProductStatistics();
    
    // Get monthly sales
    @Query("SELECT MONTH(s.saleDate), SUM(s.totalAmount) FROM Sales s WHERE s.status = 'Completed' AND YEAR(s.saleDate) = :year GROUP BY MONTH(s.saleDate)")
    List<Object[]> getMonthlySales(int year);
}
