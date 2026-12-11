package com.example.smartprojectplanner.repository;

import com.example.smartprojectplanner.model.Task;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class TaskRepository {

    private final JdbcTemplate jdbcTemplate;

    public TaskRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Task> taskRowMapper = (rs, rowNum) -> {
        Task task = new Task();

        task.setId(rs.getInt("id"));
        task.setName(rs.getString("name"));
        task.setSubProjectId(rs.getInt("sub_project_id"));
        task.setParentTaskId(rs.getObject("parent_task_id", Integer.class)); // null hvis ingen forælder
        task.setEstimatedHours(rs.getObject("estimated_hours", Double.class)); // US6: null hvis ikke angivet
        task.setStartDate(rs.getObject("start_date", LocalDate.class));
        task.setDeadline(rs.getObject("deadline", LocalDate.class));

        return task;
    };

    // Opret opgave
    public void save(Task task) {
        String sql = """
                INSERT INTO task (name, sub_project_id, parent_task_id, estimated_hours, start_date, deadline)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                task.getName(),
                task.getSubProjectId(),
                task.getParentTaskId(),
                task.getEstimatedHours(),
                task.getStartDate(),
                task.getDeadline()
        );
    }

    // Hent alle opgaver
    public List<Task> findAll() {
        return jdbcTemplate.query("SELECT * FROM task", taskRowMapper);
    }

    // Hent opgaver under et bestemt delprojekt
    public List<Task> findBySubProjectId(int subProjectId) {
        String sql = "SELECT * FROM task WHERE sub_project_id = ?";
        return jdbcTemplate.query(sql, taskRowMapper, subProjectId);
    }

    // Hent delopgaver under en bestemt opgave
    public List<Task> findByParentTaskId(int parentTaskId) {
        String sql = "SELECT * FROM task WHERE parent_task_id = ?";
        return jdbcTemplate.query(sql, taskRowMapper, parentTaskId);
    }

    // Hent en bestemt opgave
    public Task findById(int id) {
        String sql = "SELECT * FROM task WHERE id = ?";
        List<Task> tasks = jdbcTemplate.query(sql, taskRowMapper, id);

        return tasks.isEmpty() ? null : tasks.get(0);
    }

    // Opdater opgave
    public void update(Task task) {
        String sql = """
                UPDATE task
                SET name = ?, sub_project_id = ?, parent_task_id = ?,
                    estimated_hours = ?, start_date = ?, deadline = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(
                sql,
                task.getName(),
                task.getSubProjectId(),
                task.getParentTaskId(),
                task.getEstimatedHours(),
                task.getStartDate(),
                task.getDeadline(),
                task.getId()
        );
    }

    // Slet opgave
    public void deleteById(int id) {
        jdbcTemplate.update("DELETE FROM task WHERE id = ?", id);
    }
}