package com.example.sales.Procurement;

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
@RequestMapping("/purchase-requests")
public class PurchaseRequestController {

    @Autowired
    private PurchaseRequestRepository purchaseRequestRepository;

    @GetMapping
    public String listPurchaseRequests(HttpSession session, Model model,
                                     @RequestParam(defaultValue="0") int page,
                                     @RequestParam(defaultValue="10") int size,
                                     @RequestParam(defaultValue = "") String search,
                                     @RequestParam(defaultValue = "") String department,
                                     @RequestParam(defaultValue = "") String status) {
        if(session.getAttribute("user") == null) return "redirect:/";

        User user = (User) session.getAttribute("user");
        Pageable pageable = PageRequest.of(page, size);
        Page<PurchaseRequest> requestPage;

        // Apply filters based on search criteria
        if(!search.isEmpty() && !department.isEmpty() && !status.isEmpty()) {
            requestPage = purchaseRequestRepository.findByRequesterNameContainingIgnoreCaseAndDepartment(search, department, pageable)
                    .map(pr -> status.equals(pr.getStatus()) ? pr : null)
                    .map(pr -> pr != null ? pr : null);
        } else if(!search.isEmpty() && !department.isEmpty()) {
            requestPage = purchaseRequestRepository.findByRequesterNameContainingIgnoreCaseAndDepartment(search, department, pageable);
        } else if(!search.isEmpty() && !status.isEmpty()) {
            requestPage = purchaseRequestRepository.findByRequesterNameContainingIgnoreCaseAndStatus(search, status, pageable);
        } else if(!search.isEmpty()) {
            requestPage = purchaseRequestRepository.findByRequesterNameContainingIgnoreCase(search, pageable);
        } else if(!department.isEmpty()) {
            requestPage = purchaseRequestRepository.findByDepartment(department, pageable);
        } else if(!status.isEmpty()) {
            requestPage = purchaseRequestRepository.findByStatus(status, pageable);
        } else {
            requestPage = purchaseRequestRepository.findAll(pageable);
        }

        model.addAttribute("purchaseRequests", requestPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", requestPage.getTotalPages());
        model.addAttribute("userRole", user.getRole());
        model.addAttribute("user", user);

        return "purchase-request-list";
    }

    @GetMapping("/add")
    public String showForm(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        
        model.addAttribute("purchaseRequest", new PurchaseRequest());
        model.addAttribute("user", user);
        return "purchase-request-form";
    }

    @PostMapping("/save")
    public String savePurchaseRequest(@ModelAttribute PurchaseRequest purchaseRequest, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        
        purchaseRequest.setStatus("Pending");
        purchaseRequest.setRequestDate(LocalDate.now());
        purchaseRequestRepository.save(purchaseRequest);
        return "redirect:/purchase-requests";
    }

    @GetMapping("/edit/{id}")
    public String editPurchaseRequest(@PathVariable Long id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/purchase-requests";
        
        PurchaseRequest request = purchaseRequestRepository.findById(id).orElseThrow();
        model.addAttribute("purchaseRequest", request);
        model.addAttribute("user", user);
        return "purchase-request-form";
    }

    @GetMapping("/approve/{id}")
    public String approveRequest(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/purchase-requests";
        
        PurchaseRequest request = purchaseRequestRepository.findById(id).orElseThrow();
        request.setStatus("Approved");
        request.setApprovalDate(LocalDate.now());
        request.setApprovedBy(user.getUsername());
        purchaseRequestRepository.save(request);
        
        return "redirect:/purchase-requests";
    }

    @GetMapping("/reject/{id}")
    public String rejectRequest(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/purchase-requests";
        
        PurchaseRequest request = purchaseRequestRepository.findById(id).orElseThrow();
        request.setStatus("Rejected");
        request.setApprovalDate(LocalDate.now());
        request.setApprovedBy(user.getUsername());
        purchaseRequestRepository.save(request);
        
        return "redirect:/purchase-requests";
    }

    @GetMapping("/delete/{id}")
    public String deleteRequest(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/purchase-requests";
        
        purchaseRequestRepository.deleteById(id);
        return "redirect:/purchase-requests";
    }
}