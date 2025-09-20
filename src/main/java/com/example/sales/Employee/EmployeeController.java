package com.example.sales.Employee;

import com.example.sales.User.User;
import com.example.sales.User.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;
    @GetMapping
    public String listEmployees(HttpSession session, Model model,
                                @RequestParam(defaultValue="0") int page,
                                @RequestParam(defaultValue="10") int size,
                                @RequestParam(defaultValue = "")String search,
                                @RequestParam(defaultValue = "")String department) {
        if(session.getAttribute("user") == null) return "redirect:/";

        Pageable pageable = PageRequest.of(page, size);
        Page<Employee> employeePage;
        if(!search.isEmpty() && !department.isEmpty()){
            employeePage = employeeRepository.findByNameContainingIgnoreCaseAndDepartment(search, department, pageable);
        }
        else if(!search.isEmpty()){
            employeePage = employeeRepository.findByNameContainingIgnoreCase(search,pageable);
        }
        else if(!department.isEmpty()){
            employeePage = employeeRepository.findByDepartment(department,pageable);
        }
        else{
            employeePage = employeeRepository.findAll(pageable);
        }

        model.addAttribute("employees", employeePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", employeePage.getTotalPages());

        // Check user role
        model.addAttribute("userRole", ((User)session.getAttribute("user")).getRole());

        return "employee-list";
    }

    @GetMapping("/add")
    public String showForm(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user ==null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/employees";
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        employeeRepository.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable Long id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user ==null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/employees";
        if(session.getAttribute("user") == null) return "redirect:/";
        Employee emp = employeeRepository.findById(id).orElseThrow();
        model.addAttribute("employee", emp);
        return "employee-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/employees";
        employeeRepository.deleteById(id);
        return "redirect:/employees";
    }
}
