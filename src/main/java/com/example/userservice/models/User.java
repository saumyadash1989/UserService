package com.example.userservice.models;

import com.example.userservice.dtos.UserDto;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class User extends BaseModel {
    private String name;
    @ManyToMany(fetch = FetchType.EAGER)
    private List<Role> roles;
    private String email;
    private String password;

    public static UserDto from(User user){
        if(user==null){
            return null;
        }
        UserDto userDto=new UserDto();
        userDto.setEmail(user.getEmail());
        userDto.setUsername(user.getName());
        return userDto;

    }
}
