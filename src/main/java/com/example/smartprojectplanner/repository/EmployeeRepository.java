
package com.example.smartprojectplanner.repository;

import com.example.smartprojectplanner.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Employee> employeeRowMapper = (rs, rowNum) -> {
        Employee employee = new Employee();

        employee.setId(rs.getInt("id"));
        employee.setName(rs.getString("name"));
        employee.setCompetence(rs.getString("competence"));
        employee.setWeeklyCapacity(rs.getDouble("weekly_capacity"));

        return employee;
    };

    // Hent alle medarbejdere
    public List<Employee> findAll() {
        String sql = "SELECT * FROM employee";
        return jdbcTemplate.query(sql, employeeRowMapper);
    }

    // Hent en bestemt medarbejder
    public Employee findById(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        List<Employee> employees = jdbcTemplate.query(sql, employeeRowMapper, id);

        return employees.isEmpty() ? null : employees.get(0);
    }
}
