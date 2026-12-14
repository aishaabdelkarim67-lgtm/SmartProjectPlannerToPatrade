package com.example.smartprojectplanner.service;

import org.springframework.stereotype.Service;

@Service
public class PlanningService {

    public boolean isOverloaded(double assignedHours, double capacity) {
        return assignedHours > capacity;
    }

    public double calculateOverload(double assignedHours, double capacity) {
        if (isOverloaded(assignedHours, capacity)) {
            return assignedHours - capacity;
        }

        return 0;
    }

    public String getOverloadWarning(double assignedHours, double capacity) {
        if (isOverloaded(assignedHours, capacity)) {
            return "Medarbejderen er overbelastet";
        }

        return "";
    }
}