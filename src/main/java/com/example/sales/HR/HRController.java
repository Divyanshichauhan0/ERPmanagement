package com.example.sales.HR;

import com.example.sales.Employee.Employee;
import com.example.sales.Employee.EmployeeRepository;
import com.example.sales.User.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
@RequestMapping("/hr")
public class HRController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping
    public String hrDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/dashboard";
        
        // Get employee statistics
        long totalEmployees = employeeRepository.count();
        long activeEmployees = employeeRepository.count() - employeeRepository.countByHasLeftTrue();
        long leftEmployees = employeeRepository.countByHasLeftTrue();
        
        // Get department statistics
        List<Object[]> deptStats = employeeRepository.countEmployeesByDepartment();
        
        model.addAttribute("totalEmployees", totalEmployees);
        model.addAttribute("activeEmployees", activeEmployees);
        model.addAttribute("leftEmployees", leftEmployees);
        model.addAttribute("deptStats", deptStats);
        model.addAttribute("user", user);
        
        return "hr-dashboard";
    }

    @GetMapping("/reports")
    public String hrReports(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/dashboard";
        
        // Get all employees for reports
        List<Employee> employees = employeeRepository.findAll();
        List<Object[]> deptStats = employeeRepository.countEmployeesByDepartment();
        
        model.addAttribute("employees", employees);
        model.addAttribute("deptStats", deptStats);
        model.addAttribute("user", user);
        
        return "hr-reports";
    }
}
