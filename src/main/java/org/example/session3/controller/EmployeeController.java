package org.example.session3.controller;

import org.example.session3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @GetMapping
    public String showEmployees(Model model) {
        List<Employee> employees = List.of(
                new Employee(1, "Nguyen Van An", "IT", 1200.0),
                new Employee(2, "Tran Thi Binh", "HR", 950.0),
                new Employee(3, "Le Quoc Cuong", "Finance", 1500.0)
        );

        model.addAttribute("employees", employees);
        return "employees";
    }
}
