package com.example.sales.Procurement;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PurchaseRequestRepository extends JpaRepository<PurchaseRequest, Long> {
    
    // Find by requester name
    Page<PurchaseRequest> findByRequesterNameContainingIgnoreCase(String requesterName, Pageable pageable);
    
    // Find by department
    Page<PurchaseRequest> findByDepartment(String department, Pageable pageable);
    
    // Find by status
    Page<PurchaseRequest> findByStatus(String status, Pageable pageable);
    
    // Find by item containing
    Page<PurchaseRequest> findByItemContainingIgnoreCase(String item, Pageable pageable);
    
    // Combined search
    Page<PurchaseRequest> findByRequesterNameContainingIgnoreCaseAndDepartment(String requesterName, String department, Pageable pageable);
    
    // Find by requester name and status
    Page<PurchaseRequest> findByRequesterNameContainingIgnoreCaseAndStatus(String requesterName, String status, Pageable pageable);
    
    // Count by status
    long countByStatus(String status);
    
    // Get status statistics
    @Query("SELECT pr.status, COUNT(pr) FROM PurchaseRequest pr GROUP BY pr.status")
    List<Object[]> getStatusStatistics();
    
    // Get department statistics
    @Query("SELECT pr.department, COUNT(pr) FROM PurchaseRequest pr GROUP BY pr.department")
    List<Object[]> getDepartmentStatistics();
}