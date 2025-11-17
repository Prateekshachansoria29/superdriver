package com.udacity.jwdnd.course1.cloudstorage.Mapper;

import org.apache.ibatis.annotations.*;

import com.udacity.jwdnd.course1.cloudstorage.model.User;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM USERS WHERE username = #{username}")
    User getUserByUsername(String username);

    @Select("SELECT * FROM USERS WHERE userid = #{userid}")
    User getUserById(Integer userid);

    @Insert("INSERT INTO USERS(username, salt, password, firstname, lastname) " +
            "VALUES(#{username}, #{salt}, #{password}, #{firstname}, #{lastname})")
    @Options(useGeneratedKeys = true, keyProperty = "userid")
    int insert(User user);

    @Update("UPDATE USERS SET username=#{username}, password=#{password}, salt=#{salt}, firstname=#{firstname}, lastname=#{lastname} WHERE userid=#{userid}")
    int update(User user);

    @Delete("DELETE FROM USERS WHERE userid=#{userid}")
    int delete(Integer userid);
}