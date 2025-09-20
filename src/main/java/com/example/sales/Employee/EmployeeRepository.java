package com.example.sales.Employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import java.awt.event.PaintEvent;
import java.util.*;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    //Pagination
    Page<Employee> findAll(Pageable pageable);
    //Search by name containing a keyword (case-insensitive)
    Page<Employee> findByNameContainingIgnoreCase(String name,Pageable pageable);

    //Filter by dept
    Page<Employee> findByDepartment(String department, Pageable pageable);

    //Combined: name contains and department
    Page<Employee> findByNameContainingIgnoreCaseAndDepartment(String name, String department, Pageable pageable);

    //JPQL (Java Persistence Query Language - custom query)
    @Query("SELECT e.department, COUNT(e) FROM Employee e GROUP BY e.department")
    List<Object[]> countEmployeesByDepartment();

    //derived query method
    long countByHasLeftTrue();
}
