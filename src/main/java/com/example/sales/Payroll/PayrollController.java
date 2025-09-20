package com.example.sales.Payroll;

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
@RequestMapping("/payroll")
public class PayrollController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping
    public String payrollDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/dashboard";
        
        // Get all active employees
        List<Employee> employees = employeeRepository.findAll();
        long totalEmployees = employeeRepository.count();
        
        // Calculate total payroll
        double totalPayroll = employees.stream()
                .filter(emp -> !emp.isHasLeft())
                .mapToDouble(Employee::getSalary)
                .sum();
        
        // Calculate average salary
        double averageSalary = employees.stream()
                .filter(emp -> !emp.isHasLeft())
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
        
        model.addAttribute("employees", employees);
        model.addAttribute("totalEmployees", totalEmployees);
        model.addAttribute("totalPayroll", totalPayroll);
        model.addAttribute("averageSalary", averageSalary);
        model.addAttribute("user", user);
        
        return "payroll-dashboard";
    }

    @GetMapping("/reports")
    public String payrollReports(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user == null) return "redirect:/";
        if(!"manager".equals(user.getRole())) return "redirect:/dashboard";
        
        // Get all employees for payroll reports
        List<Employee> employees = employeeRepository.findAll();
        
        // Calculate department-wise payroll
        double hrPayroll = employees.stream()
                .filter(emp -> "HR".equals(emp.getDepartment()) && !emp.isHasLeft())
                .mapToDouble(Employee::getSalary)
                .sum();
        
        double financePayroll = employees.stream()
                .filter(emp -> "Finance".equals(emp.getDepartment()) && !emp.isHasLeft())
                .mapToDouble(Employee::getSalary)
                .sum();
        
        double salesPayroll = employees.stream()
                .filter(emp -> "Sales".equals(emp.getDepartment()) && !emp.isHasLeft())
                .mapToDouble(Employee::getSalary)
                .sum();
        
        double itPayroll = employees.stream()
                .filter(emp -> "IT".equals(emp.getDepartment()) && !emp.isHasLeft())
                .mapToDouble(Employee::getSalary)
                .sum();
        
        model.addAttribute("employees", employees);
        model.addAttribute("hrPayroll", hrPayroll);
        model.addAttribute("financePayroll", financePayroll);
        model.addAttribute("salesPayroll", salesPayroll);
        model.addAttribute("itPayroll", itPayroll);
        model.addAttribute("user", user);
        
        return "payroll-reports";
    }
}
