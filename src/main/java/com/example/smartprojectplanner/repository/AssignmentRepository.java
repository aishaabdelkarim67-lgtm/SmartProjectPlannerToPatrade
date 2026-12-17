

package com.example.smartprojectplanner.repository;

import com.example.smartprojectplanner.model.Assignment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AssignmentRepository {

    private final JdbcTemplate jdbcTemplate;

    public AssignmentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Assignment> assignmentRowMapper = (rs, rowNum) -> {
        Assignment assignment = new Assignment();

        assignment.setId(rs.getInt("id"));
        assignment.setTaskId(rs.getInt("task_id"));
        assignment.setEmployeeId(rs.getInt("employee_id"));
        assignment.setAssignedHours(rs.getDouble("assigned_hours"));

        return assignment;
    };

    // Opret tildeling
    public void save(Assignment assignment) {
        String sql = """
                INSERT INTO assignment (task_id, employee_id, assigned_hours)
                VALUES (?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                assignment.getTaskId(),
                assignment.getEmployeeId(),
                assignment.getAssignedHours()
        );
    }

    // Hent tildelinger på en bestemt opgave
    public List<Assignment> findByTaskId(int taskId) {
        String sql = "SELECT * FROM assignment WHERE task_id = ?";
        return jdbcTemplate.query(sql, assignmentRowMapper, taskId);
    }

    // Hent tildelinger for en bestemt medarbejder
    public List<Assignment> findByEmployeeId(int employeeId) {
        String sql = "SELECT * FROM assignment WHERE employee_id = ?";
        return jdbcTemplate.query(sql, assignmentRowMapper, employeeId);
    }

    // Hent alle tildelinger
    public List<Assignment> findAll() {
        String sql = "SELECT * FROM assignment";
        return jdbcTemplate.query(sql, assignmentRowMapper);
    }
}
