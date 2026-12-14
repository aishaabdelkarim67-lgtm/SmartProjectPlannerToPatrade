package com.example.smartprojectplanner;

import com.example.smartprojectplanner.service.PlanningService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlanningServiceTest {

    private final PlanningService planningService = new PlanningService();

    @Test
    public void testNotOverloaded() {
        assertFalse(planningService.isOverloaded(30, 37));
    }

    @Test
    public void testEqualCapacity() {
        assertFalse(planningService.isOverloaded(37, 37));
    }

    @Test
    public void testOverloaded() {
        assertTrue(planningService.isOverloaded(42, 37));
    }

    @Test
    public void testCalculateOverload() {
        assertEquals(5.0, planningService.calculateOverload(42, 37));
    }
    @Test
    public void testOverloadWarning() {
        assertEquals("Medarbejderen er overbelastet",
                planningService.getOverloadWarning(42, 37));
    }

    @Test
    public void testNoOverloadWarning() {
        assertEquals("",
                planningService.getOverloadWarning(30, 37));
    }
}