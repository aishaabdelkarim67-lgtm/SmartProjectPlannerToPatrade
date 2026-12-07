package com.example.smartprojectplanner.repository;

import com.example.smartprojectplanner.model.Task;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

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

        return task;
    };

    // Opret opgave
    public void save(Task task) {
        String sql = """
                INSERT INTO task (name, sub_project_id)
                VALUES (?, ?)
                """;

        jdbcTemplate.update(
                sql,
                task.getName(),
                task.getSubProjectId()
        );
    }

    // Hent alle opgaver
    public List<Task> findAll() {
        String sql = "SELECT * FROM task";

        return jdbcTemplate.query(sql, taskRowMapper);
    }

    // Hent opgaver under et bestemt delprojekt
    public List<Task> findBySubProjectId(int subProjectId) {
        String sql = "SELECT * FROM task WHERE sub_project_id = ?";

        return jdbcTemplate.query(
                sql,
                taskRowMapper,
                subProjectId
        );
    }

    // Hent en bestemt opgave
    public Task findById(int id) {
        String sql = "SELECT * FROM task WHERE id = ?";

        List<Task> tasks =
                jdbcTemplate.query(sql, taskRowMapper, id);

        if (tasks.isEmpty()) {
            return null;
        }

        return tasks.get(0);
    }

    // Opdater opgave
    public void update(Task task) {
        String sql = """
                UPDATE task
                SET name = ?, sub_project_id = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(
                sql,
                task.getName(),
                task.getSubProjectId(),
                task.getId()
        );
    }

    // Slet opgave
    public void deleteById(int id) {
        String sql = "DELETE FROM task WHERE id = ?";

        jdbcTemplate.update(sql, id);
    }
}
