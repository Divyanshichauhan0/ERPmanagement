package com.example.sales.Order;

import com.example.sales.User.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.util.UUID;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping
    public String listOrders(HttpSession session, Model model,
                           @RequestParam(defaultValue="0") int page,
                           @RequestParam(defaultValue="10") int size,
                           @RequestParam(defaultValue = "") String search,
                           @RequestParam(defaultValue = "") String product,
                           @RequestParam(defaultValue = "") String status) {
        if(session.getAttribute("user") == null) return "redirect:/";

        User user = (User) session.getAttribute("user");
        Pageable pageable = PageRequest.of(page, size);
        Page<Order> orderPage;

        // Apply filters based on search criteria
        if(!search.isEmpty() && !product.isEmpty() && !status.isEmpty()) {
            orderPage = orderRepository.findByCustomerNameContainingIgnoreCaseAndProductContainingIgnoreCase(search, product, pageable)
                    .map(order -> status.equals(order.getStatus()) ? order : null)
                    .map(order -> order != null ? order : null);
        } else if(!search.isEmpty() && !product.isEmpty()) {
            orderPage = orderRepository.findByCustomerNameContainingIgnoreCaseAndProductContainingIgnoreCase(search, product, pageable);
        } else if(!search.isEmpty() && !status.isEmpty()) {
            orderPage = orderRepository.findByCustomerNameContainingIgnoreCaseAndStatus(search, status, pageable);
        } else if(!search.isEmpty()) {
            orderPage = orderRepository.findByCustomerNameContainingIgnoreCase(search, pageable);
        } else if(!product.isEmpty()) {
            orderPage = orderRepository.findByProductContainingIgnoreCase(product, pageable);
        } else if(!status.isEmpty()) {
            orderPage = orderRepository.findByStatus(status, pageable);
        } else {
            orderPage = orderRepository.findAll(pageable);
        }

        model.addAttribute("orders", orderPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", orderPage.getTotalPages());
        model.addAttribute("userRole", user.getRole());
        model.addAttribute("user", user);

        return "order-list";
    }

    @GetMapping("/add")
    public String showForm(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        
        Order order = new Order();
        order.setOrderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        model.addAttribute("order", order);
        model.addAttribute("user", user);
        return "order-form";
    }

    @PostMapping("/save")
    public String saveOrder(@ModelAttribute Order order, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        
        // Calculate total amount
        if(order.getQuantity() != null && order.getUnitPrice() != null) {
            order.setTotalAmount(order.getQuantity() * order.getUnitPrice());
        }
        
        order.setOrderBy(user.getUsername());
        order.setOrderDate(LocalDate.now());
        orderRepository.save(order);
        return "redirect:/orders";
    }

    @GetMapping("/edit/{id}")
    public String editOrder(@PathVariable Long id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/orders";
        
        Order order = orderRepository.findById(id).orElseThrow();
        model.addAttribute("order", order);
        model.addAttribute("user", user);
        return "order-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/orders";
        
        orderRepository.deleteById(id);
        return "redirect:/orders";
    }

    @GetMapping("/confirm/{id}")
    public String confirmOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/orders";
        
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus("Confirmed");
        orderRepository.save(order);
        
        return "redirect:/orders";
    }

    @GetMapping("/ship/{id}")
    public String shipOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/orders";
        
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus("Shipped");
        orderRepository.save(order);
        
        return "redirect:/orders";
    }

    @GetMapping("/deliver/{id}")
    public String deliverOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/orders";
        
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus("Delivered");
        order.setActualDeliveryDate(LocalDate.now());
        orderRepository.save(order);
        
        return "redirect:/orders";
    }

    @GetMapping("/cancel/{id}")
    public String cancelOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/orders";
        
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus("Cancelled");
        orderRepository.save(order);
        
        return "redirect:/orders";
    }
}
