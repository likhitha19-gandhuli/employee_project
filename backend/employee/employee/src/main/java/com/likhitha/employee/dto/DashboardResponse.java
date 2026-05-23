package com.likhitha.employee.dto;

import lombok.Data;
import java.util.Map;

@Data
public class DashboardResponse {
    private CardStats cards;
    private ChartStats charts;

    @Data
    public static class CardStats {
        private long totalEmployees;
        private long totalManagers;
        private long totalDevelopers;
        private double totalSalary;
    }

    @Data
    public static class ChartStats {
        private Map<String, Long> roleDistribution;
    }
}
