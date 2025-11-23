package com.stadium.rewarding.repository.mybatis;

import com.stadium.rewarding.entity.Point;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PointRepository {
    
    @Select("SELECT * FROM t_point")
    @Results(id="PointDataResult", value={
        @Result(column="user_name", property="userName"),
        @Result(column="task_name", property="taskName"),
        @Result(column="score", property="score"),
        @Result(column="remark", property="remark"),
        @Result(column="created_date", property="createdDate")
    })
    List<Point> findPoints();
    
    @Select("SELECT * FROM t_point WHERE user_name=#{userName} AND task_name=#{taskName}")
    @ResultMap("PointDataResult")
    Point getPointByUserAndTask(@Param("userName") String userName, @Param("taskName") String taskName);
    
    @Insert("INSERT INTO t_point (user_name, task_name, score, remark, created_date) VALUES (#{userName}, #{taskName}, #{score}, #{remark}, #{createdDate})")
    int insertPoint(Point point);
    
    @Update("UPDATE t_point SET score=#{score}, remark=#{remark}, created_date=#{createdDate} WHERE user_name=#{userName} AND task_name=#{taskName}")
    int updatePoint(Point point);
    
    @Delete("DELETE FROM t_point WHERE user_name=#{userName} AND task_name=#{taskName}")
    int deletePoint(@Param("userName") String userName, @Param("taskName") String taskName);
    
    @Select("<script>" +
            "SELECT * FROM t_point WHERE user_name IN " +
            "<foreach item='item' index='index' collection='userNames' open='(' separator=',' close=')'>" +
            "#{item}" +
            "</foreach>" +
            "</script>")
    @ResultMap("PointDataResult")
    List<Point> searchPoints(@Param("userNames") List<String> userNames);
}