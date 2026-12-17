package com.example.smartprojectplanner.repository;

import com.example.smartprojectplanner.model.Project;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public class ProjectRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProjectRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Project> projectRowMapper = (rs, rowNum) -> {
        Project project = new Project();

        project.setId(rs.getInt("id"));
        project.setName(rs.getString("name"));
        project.setDescription(rs.getString("description"));

        Date startDate = rs.getDate("start_date");
        if (startDate != null) {
            project.setStartDate(startDate.toLocalDate());
        }

        Date deadline = rs.getDate("deadline");
        if (deadline != null) {
            project.setDeadline(deadline.toLocalDate());
        }

        project.setStatus(rs.getString("status"));

        return project;
    };

    public void save(Project project) {
        String sql = """
                INSERT INTO projects
                (name, description, start_date, deadline, status)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                project.getName(),
                project.getDescription(),
                project.getStartDate(),
                project.getDeadline(),
                project.getStatus()
        );
    }

    public List<Project> findAll() {
        String sql = "SELECT * FROM projects";

        return jdbcTemplate.query(sql, projectRowMapper);
    }
    public List<Project> searchByName(String name) {
        String sql = "SELECT * FROM projects WHERE name LIKE ?";

        return jdbcTemplate.query(sql, projectRowMapper, "%" + name + "%");
    }
    public Project findById(int id) {
        String sql = "SELECT * FROM projects WHERE id = ?";

        List<Project> projects =
                jdbcTemplate.query(sql, projectRowMapper, id);

        if (projects.isEmpty()) {
            return null;
        }

        return projects.get(0);
    }

    public void update(Project project) {
        String sql = """
                UPDATE projects
                SET name = ?, description = ?, start_date = ?,
                    deadline = ?, status = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(
                sql,
                project.getName(),
                project.getDescription(),
                project.getStartDate(),
                project.getDeadline(),
                project.getStatus(),
                project.getId()
        );
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM projects WHERE id = ?";

        jdbcTemplate.update(sql, id);
    }

    public List<Project> searchByName(String search){
        String sql = """
                SELECT *
                        FROM projects
                        WHERE LOWER(name) LIKE LOWER(?)
                        """;
        return jdbcTemplate.query(
                sql,
                projectRowMapper,
                "%" +search +"%"
        );

    }
}