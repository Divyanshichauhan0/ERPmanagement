//
//package com.example.sales;
//
//import org.apache.poi.ss.usermodel.Cell;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import com.example.sales.Employee.*;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.IOException;
//import java.util.List;
//@Controller
//public class ExportController {
//    @GetMapping("/employees/export")
//        public static ByteArrayInputStream export(List<Employee> employees) throws IOException {
//            String[] columns = {"ID", "Name", "Email", "Department", "Salary", "Has Left"}; // add more when  needed
//
//            try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
//                Sheet sheet = workbook.createSheet("Employees");
//
//                // Header Row
//                Row headerRow = sheet.createRow(0);
//                for (int i = 0; i < columns.length; i++) {
//                    Cell cell = headerRow.createCell(i);
//                    cell.setCellValue(columns[i]);
//                }
//
//                // Data Rows
//                int rowIdx = 1;
//                for (Employee emp : employees) {
//                    Row row = sheet.createRow(rowIdx++);
//
//                    row.createCell(0).setCellValue(emp.getId());
//                    row.createCell(1).setCellValue(emp.getName());
//                    row.createCell(2).setCellValue(emp.getEmail());
//                    row.createCell(3).setCellValue(emp.getDepartment());
//                    row.createCell(4).setCellValue(emp.getSalary());
//                    row.createCell(5).setCellValue(emp.isHasLeft() ? "Yes" : "No"); // new field
//                }
//
//                workbook.write(out);
//                return new ByteArrayInputStream(out.toByteArray());
//            }
//        }
//    }
//
//
//
//
//

package com.example.sales;
import com.example.sales.Employee.*;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Controller
public class ExportController {

    @Autowired
    private EmployeeRepository employeeRepository; // or EmployeeService

    @GetMapping("/employee/export")
    public ResponseEntity<InputStreamResource> exportEmployees() throws IOException {
        List<Employee> employees = employeeRepository.findAll(); // fetch from DB

        String[] columns = {"ID", "Name", "Email", "Department", "Salary", "Has Left"};

        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Employees");

            // Header Row
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
            }

            // Data Rows
            int rowIdx = 1;
            for (Employee emp : employees) {
                Row row = sheet.createRow(rowIdx++);

                row.createCell(0).setCellValue(emp.getId());
                row.createCell(1).setCellValue(emp.getName());
                row.createCell(2).setCellValue(emp.getEmail());
                row.createCell(3).setCellValue(emp.getDepartment());
                row.createCell(4).setCellValue(emp.getSalary());
                row.createCell(5).setCellValue(emp.isHasLeft() ? "Yes" : "No");
            }

            workbook.write(out);

            ByteArrayInputStream in = new ByteArrayInputStream(out.toByteArray());

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=employees.xlsx")
                    .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .body(new InputStreamResource(in));
        }
    }
}
