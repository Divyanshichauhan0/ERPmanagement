//package com.example.sales.Procurement;
//
//import com.example.sales.Employee.Employee;
//import jakarta.persistence.*;
//import java.time.LocalDate;
//
//@Entity
//public class PurchaseOrder {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @OneToOne
//    @JoinColumn(name="request_id")
//    private PurchaseRequest request;
//
//    @ManyToOne
//    @JoinColumn(name="manager_id")
//    private Employee manager;
//
//    private LocalDate orderDate = LocalDate.now();
//    private String status = "Created";
//
//    // Getters and setters
//    // ...
//}
