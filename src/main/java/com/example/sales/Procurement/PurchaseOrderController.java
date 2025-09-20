//package com.example.sales.Procurement;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@Controller
//@RequestMapping("/procurement/orders")
//public class PurchaseOrderController {
//
//    @Autowired
//    private PurchaseOrderRepository orderRepository;
//
//    @GetMapping
//    public String listOrders(Model model){
//        List<PurchaseOrder> orders = orderRepository.findAll();
//        model.addAttribute("orders", orders);
//        return "purchase-order-list";
//    }
//}
