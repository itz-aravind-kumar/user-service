package com.example.userservice.repository;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.userservice.model.User;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class UserRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public int save(User user){
        user.setId(UUID.randomUUID());  
        String sql="INSERT INTO users (id,name,email,phone,address,created_at) VALUES (?,?,?,?,?,?)";
        return jdbcTemplate.update(sql,user.getId(),user.getName(),user.getEmail(),user.getPhone(),user.getAddress(),user.getCreatedAt());
    }

    public int update(User user){
        String sql="UPDATE users SET name=?, email=?, phone=?, address=? WHERE id=?";
        return jdbcTemplate.update(sql,user.getName(),user.getEmail(),user.getPhone(),user.getAddress(),user.getId());
    }

    // public User findById(UUID id){
    //     String sql="SELECT * FROM users WHERE id=?";
    //     return jdbcTemplate.queryForObject(sql,)
    // }







    
}
