package com.example.sales.Order;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    
    // Find by order number
    Page<Order> findByOrderNumberContainingIgnoreCase(String orderNumber, Pageable pageable);
    
    // Find by customer name
    Page<Order> findByCustomerNameContainingIgnoreCase(String customerName, Pageable pageable);
    
    // Find by product
    Page<Order> findByProductContainingIgnoreCase(String product, Pageable pageable);
    
    // Find by status
    Page<Order> findByStatus(String status, Pageable pageable);
    
    // Find by order by
//    Page<Order> findByOrderByContainingIgnoreCase(String orderBy, Pageable pageable);
    
    // Find by date range
    Page<Order> findByOrderDateBetween(LocalDate startDate, LocalDate endDate, Pageable pageable);
    
    // Combined search
    Page<Order> findByCustomerNameContainingIgnoreCaseAndProductContainingIgnoreCase(String customerName, String product, Pageable pageable);
    
    // Find by customer and status
    Page<Order> findByCustomerNameContainingIgnoreCaseAndStatus(String customerName, String status, Pageable pageable);
    
    // Count by status
    long countByStatus(String status);
    
    // Get total order amount
    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.status IN ('Confirmed', 'Shipped', 'Delivered')")
    Double getTotalOrderAmount();
    
    // Get order statistics by status
    @Query("SELECT o.status, COUNT(o) FROM Order o GROUP BY o.status")
    List<Object[]> getStatusStatistics();
    
    // Get order statistics by product
    @Query("SELECT o.product, COUNT(o), SUM(o.totalAmount) FROM Order o WHERE o.status IN ('Confirmed', 'Shipped', 'Delivered') GROUP BY o.product")
    List<Object[]> getProductStatistics();
    
    // Get monthly orders
    @Query("SELECT MONTH(o.orderDate), COUNT(o), SUM(o.totalAmount) FROM Order o WHERE YEAR(o.orderDate) = :year GROUP BY MONTH(o.orderDate)")
    List<Object[]> getMonthlyOrders(int year);
    
    // Find orders by order number (exact match)
    Order findByOrderNumber(String orderNumber);
}
