package com.likhitha.employee.controller;

import com.likhitha.employee.dto.DashboardResponse;
import com.likhitha.employee.model.Employee;
import com.likhitha.employee.service.EmployeeService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final EmployeeService employeeService;

    public DashboardController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public DashboardResponse getDashboardData() {
        List<Employee> employees = employeeService.getAllEmployees();
        
        DashboardResponse response = new DashboardResponse();
        
        // Cards calculation
        DashboardResponse.CardStats cards = new DashboardResponse.CardStats();
        cards.setTotalEmployees(employees.size());
        
        long totalManagers = employees.stream()
                .filter(e -> e.getRole() != null && "Manager".equalsIgnoreCase(e.getRole().trim()))
                .count();
        cards.setTotalManagers(totalManagers);
        
        long totalDevelopers = employees.stream()
                .filter(e -> e.getRole() != null && "Developer".equalsIgnoreCase(e.getRole().trim()))
                .count();
        cards.setTotalDevelopers(totalDevelopers);
        
        double totalSalary = employees.stream()
                .mapToDouble(e -> e.getSalary() != null ? e.getSalary() : 0.0)
                .sum();
        cards.setTotalSalary(totalSalary);
        
        response.setCards(cards);
        
        // Charts calculation (Role Distribution)
        DashboardResponse.ChartStats charts = new DashboardResponse.ChartStats();
        Map<String, Long> roleDistribution = employees.stream()
                .filter(e -> e.getRole() != null && !e.getRole().trim().isEmpty())
                .collect(Collectors.groupingBy(
                        e -> e.getRole().trim(),
                        Collectors.counting()
                ));
        charts.setRoleDistribution(roleDistribution);
        
        response.setCharts(charts);
        
        return response;
    }
}
