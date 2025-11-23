package com.stadium.rewarding.repository.mybatis;

import com.stadium.rewarding.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserRepository {
    
    @Select("SELECT * FROM t_user WHERE status='A'")
    @Results(id="UserDataResult", value={
        @Result(column="user_name", property="userName"),
        @Result(column="created_date", property="createdDate"),
        @Result(column="status", property="status")
    })
    List<User> findUsers();
    
    @Select("SELECT * FROM t_user")
    @ResultMap("UserDataResult")
    List<User> findAll();
    
    @Select("SELECT * FROM t_user WHERE user_name=#{userName}")
    @ResultMap("UserDataResult")
    User getUserByUserName(String userName);
    
    @Insert("INSERT INTO t_user (user_name, created_date, status) VALUES (#{userName}, #{createdDate}, #{status})")
    int insertUser(User user);
    
    @Update("UPDATE t_user SET created_date=#{createdDate}, status=#{status} WHERE user_name=#{userName}")
    int updateUserByUserName(User user);
    
    @Delete("DELETE FROM t_user WHERE user_name=#{userName}")
    int deleteByUserName(String userName);
}