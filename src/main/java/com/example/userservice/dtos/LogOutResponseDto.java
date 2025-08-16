package com.example.userservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogOutResponseDto {
    private String token;
    private String message;

}
