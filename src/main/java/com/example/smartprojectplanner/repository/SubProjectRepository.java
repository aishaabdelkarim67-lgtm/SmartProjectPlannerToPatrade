package com.example.smartprojectplanner.repository;

import com.example.smartprojectplanner.model.SubProject;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public class SubProjectRepository {

    private final JdbcTemplate jdbcTemplate;

    public SubProjectRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<SubProject> subProjectRowMapper = (rs, rowNum) -> {
        SubProject subProject = new SubProject();

        subProject.setId(rs.getInt("id"));
        subProject.setProjectId(rs.getInt("project_Id"));
        subProject.setName(rs.getString("name"));
        subProject.setDescription(rs.getString("description"));
        subProject.setStatus(rs.getString("status"));

        Date startDate = rs.getDate("start_date");
        if (startDate != null) {
            subProject.setStartDate(startDate.toLocalDate());
        }

        Date deadline = rs.getDate("deadline");
        if (deadline != null) {
            subProject.setDeadline(deadline.toLocalDate());
        }


        return subProject;
    };

    public void save(SubProject subProject) {
        String sql = """
                INSERT INTO subprojects
                (project_id, name, description, start_date, deadline, status)
                VALUES (?, ?, ?, ?, ?,?)
                """;

        jdbcTemplate.update(
                sql,
                subProject.getProjectId(),
                subProject.getName(),
                subProject.getDescription(),
                subProject.getStartDate(),
                subProject.getDeadline(),
                subProject.getStatus()
        );
    }

    public List<SubProject> findByProjectId(int projectId) {
        String sql = """
                SELECT *
                FROM subprojects
                WHERE project_id = ?
                ORDER BY id
                """;
        return jdbcTemplate.query(
                sql,
                subProjectRowMapper,
                projectId
        );


    }
}




