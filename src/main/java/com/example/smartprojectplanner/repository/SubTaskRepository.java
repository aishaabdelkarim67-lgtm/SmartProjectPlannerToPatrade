package com.example.smartprojectplanner.repository;

import com.example.smartprojectplanner.model.SubTask;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class SubTaskRepository {

    private final JdbcTemplate jdbcTemplate;

    public SubTaskRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<SubTask>subTaskRowMapper=(rs,RowNum)->{
    SubTask subTask= new SubTask();

    subTask.setId(rs.getInt("id"));
    subTask.setName(rs.getString("Name"));
    subTask.setTaskId(rs.getInt(" task_id"));

    return subTask;
};
 // opret delopgave

public void save(SubTask subTask){
String sql= """
        INSERT INTO sub_Task(name, task_id)
        VALUES
        """;

jdbcTemplate.update(
        sql,
        subTask.getName(),
        subTask.getTaskid()
);
}

// Hent alle delopgaver
public List<SubTask>findAll(){
String sql= "SELECT *FROM sub_task";

return jdbcTemplate.query(sql,subTaskRowMapper);
}

// Hent delopgaver under en bestemt opgave
public List<SubTask>findByTaskId(int taskId) {
    String sql = "SELECT* FROM sub_task WHERE task_id=?";

    return jdbcTemplate.query(
            sql,
            subTaskRowMapper,
            taskId
    );
}
    // Find delopgave via ID
    public SubTask findById(int id) {
        String sql = "SELECT * FROM sub_task WHERE id = ?";

        List<SubTask> subTasks =
                jdbcTemplate.query(sql, subTaskRowMapper, id);

        if (subTasks.isEmpty()) {
            return null;
        }

        return subTasks.get(0);
    }


    // Opdater delopgave
    public void update(SubTask subTask) {
        String sql = """
                UPDATE sub_task
                SET name = ?, task_id = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(
                sql,
                subTask.getName(),
                subTask.getTaskid(),
                subTask.getId()
        );
    }
    // Slet delopgave
    public void deleteById(int id) {
        String sql = "DELETE FROM sub_task WHERE id = ?";

        jdbcTemplate.update(sql, id);
    }

}




