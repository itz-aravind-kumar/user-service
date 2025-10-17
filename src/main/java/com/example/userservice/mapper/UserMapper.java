package com.example.userservice.mapper;

import org.springframework.stereotype.Component;
import com.example.userservice.dto.request.UserCreateDTO;
import com.example.userservice.dto.request.UserUpdateDTO;
import com.example.userservice.model.User;



@Component
public class UserMapper {
    
    public User toEntity(UserCreateDTO userCreateDTO) {
        User user = new User();
        user.setName(userCreateDTO.getName());
        user.setEmail(userCreateDTO.getEmail());
        user.setPhone(userCreateDTO.getPhone());
        user.setAddress(userCreateDTO.getAddress());
        return user;
    }

    public User toEntity(UserUpdateDTO userUpdateDTO,User user){
        if (userUpdateDTO.getName() != null) {
            user.setName(userUpdateDTO.getName());
        }
        if (userUpdateDTO.getEmail() != null) {
            user.setEmail(userUpdateDTO.getEmail());
        }
        if (userUpdateDTO.getPhone() != null) {
            user.setPhone(userUpdateDTO.getPhone());
        }
        if (userUpdateDTO.getAddress() != null) {
            user.setAddress(userUpdateDTO.getAddress());
        }
        return user;
    }


}
