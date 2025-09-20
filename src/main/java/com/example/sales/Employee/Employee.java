package com.example.sales.Employee;

import jakarta.validation.constraints.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity // employee.java is a jpa entity which means that it maps a java clas to a database table(employee table)
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message= "Name is Required")
    private String name;

    @Pattern(regexp = "^[a-zA-Z]+", message = "Department must contain only letters")
    @NotBlank(message = "Department is Required")
    private String department;

    @NotNull(message ="This field is Required.")
    @Min(value =1000, message = "Salary should be greater than 999")
    @Max(value =100000, message="Salary should be below 1,00,000")
    private double salary;
    private String email;
    private String phone;
    private String address;
    private String position;
    private LocalDate hireDate;
    private boolean hasLeft;

    public Employee() {}
    Employee(String name, String dept, double sal){
        this.name=name;
        this.department=dept;
        this.salary=sal;
    }
    public Employee(Long id){
        this.id = id;
    }

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getName() {return name;}
    public void setName(String name) {this.name=name;}
    public String getDepartment() {return department;}
    public void setDepartment(String department) {this.department=department;}
    public double getSalary() {return salary;}
    public void setSalary(double salary) {this.salary=salary;}
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    public boolean isHasLeft() { return hasLeft; }
    public void setHasLeft(boolean hasLeft) { this.hasLeft = hasLeft; }

}
