package com.example.userservice.services;

import com.example.userservice.models.Token;
import com.example.userservice.models.User;

public interface IUserService {

    public User signUp(String username,String email, String password);
    public Token signIn(String username, String password);
    public void  logout(String token);
    public User validateToken(String token);
}
