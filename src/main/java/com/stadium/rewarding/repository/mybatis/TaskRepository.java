package com.stadium.rewarding.repository.mybatis;

import com.stadium.rewarding.entity.Task;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TaskRepository {
    
    @Select("SELECT * FROM t_task")
    @Results(id="TaskDataResult", value={
        @Result(column="task_name", property="taskName"),
        @Result(column="task_type", property="taskType"),
        @Result(column="task_desc", property="taskDesc"),
        @Result(column="created_date", property="createdDate")
    })
    List<Task> findTasks();
    
    @Select("SELECT * FROM t_task WHERE task_name=#{taskName}")
    @ResultMap("TaskDataResult")
    Task getTaskByTaskName(String taskName);
    
    @Insert("INSERT INTO t_task (task_name, task_type, task_desc, created_date) VALUES (#{taskName}, #{taskType}, #{taskDesc}, #{createdDate})")
    int insertTask(Task task);
    
    @Update("UPDATE t_task SET task_type=#{taskType}, task_desc=#{taskDesc}, created_date=#{createdDate} WHERE task_name=#{taskName}")
    int updateTaskByTaskName(Task task);
    
    @Delete("DELETE FROM t_task WHERE task_name=#{taskName}")
    int deleteByTaskName(String taskName);
}