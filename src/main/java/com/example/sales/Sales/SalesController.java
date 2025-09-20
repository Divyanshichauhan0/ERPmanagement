package com.example.sales.Sales;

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

@Controller
@RequestMapping("/sales")
public class SalesController {

    @Autowired
    private SalesRepository salesRepository;

    @GetMapping
    public String listSales(HttpSession session, Model model,
                          @RequestParam(defaultValue="0") int page,
                          @RequestParam(defaultValue="10") int size,
                          @RequestParam(defaultValue = "") String search,
                          @RequestParam(defaultValue = "") String product,
                          @RequestParam(defaultValue = "") String status) {
        if(session.getAttribute("user") == null) return "redirect:/";

        User user = (User) session.getAttribute("user");
        Pageable pageable = PageRequest.of(page, size);
        Page<Sales> salesPage;

        // Apply filters based on search criteria
        if(!search.isEmpty() && !product.isEmpty() && !status.isEmpty()) {
            salesPage = salesRepository.findByCustomerNameContainingIgnoreCaseAndProductContainingIgnoreCase(search, product, pageable)
                    .map(sale -> status.equals(sale.getStatus()) ? sale : null)
                    .map(sale -> sale != null ? sale : null);
        } else if(!search.isEmpty() && !product.isEmpty()) {
            salesPage = salesRepository.findByCustomerNameContainingIgnoreCaseAndProductContainingIgnoreCase(search, product, pageable);
        } else if(!search.isEmpty() && !status.isEmpty()) {
            salesPage = salesRepository.findByCustomerNameContainingIgnoreCaseAndStatus(search, status, pageable);
        } else if(!search.isEmpty()) {
            salesPage = salesRepository.findByCustomerNameContainingIgnoreCase(search, pageable);
        } else if(!product.isEmpty()) {
            salesPage = salesRepository.findByProductContainingIgnoreCase(product, pageable);
        } else if(!status.isEmpty()) {
            salesPage = salesRepository.findByStatus(status, pageable);
        } else {
            salesPage = salesRepository.findAll(pageable);
        }

        model.addAttribute("sales", salesPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", salesPage.getTotalPages());
        model.addAttribute("userRole", user.getRole());
        model.addAttribute("user", user);

        return "sales-list";
    }

    @GetMapping("/add")
    public String showForm(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        
        model.addAttribute("sales", new Sales());
        model.addAttribute("user", user);
        return "sales-form";
    }

    @PostMapping("/save")
    public String saveSales(@ModelAttribute Sales sales, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        
        // Calculate total amount
        if(sales.getQuantity() != null && sales.getPrice() != null) {
            sales.setTotalAmount(sales.getQuantity() * sales.getPrice());
        }
        
        sales.setSalesPerson(user.getUsername());
        sales.setSaleDate(LocalDate.now());
        salesRepository.save(sales);
        return "redirect:/sales";
    }

    @GetMapping("/edit/{id}")
    public String editSales(@PathVariable Long id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/sales";
        
        Sales sale = salesRepository.findById(id).orElseThrow();
        model.addAttribute("sales", sale);
        model.addAttribute("user", user);
        return "sales-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteSales(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/sales";
        
        salesRepository.deleteById(id);
        return "redirect:/sales";
    }

    @GetMapping("/cancel/{id}")
    public String cancelSales(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/sales";
        
        Sales sale = salesRepository.findById(id).orElseThrow();
        sale.setStatus("Cancelled");
        salesRepository.save(sale);
        
        return "redirect:/sales";
    }
}
