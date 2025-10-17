package com.example.userservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.userservice.dto.request.UserCreateDTO;
import com.example.userservice.dto.request.UserUpdateDTO;
import com.example.userservice.dto.response.UserResponseDTO;
import com.example.userservice.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import com.example.userservice.mapper.UserMapper;
import com.example.userservice.model.User;


@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserMapper userMapper;

    public int create(UserCreateDTO userRequestDTO) {
        User user=userMapper.toEntity(userRequestDTO);
        return userRepository.save(user);
    }

    public int update(UserUpdateDTO userUpdateDTO,User user) {
        user=userMapper.toEntity(userUpdateDTO,user);
        return userRepository.update(user);
    }
    
    public UserResponseDTO getUserById(String id) {
        
        return new UserResponseDTO();
    }

    public List<UserResponseDTO> getAllUsers(){
        return new ArrayList<>();
    }
}

