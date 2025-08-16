package com.example.userservice.controller;

import com.example.userservice.dtos.*;
import com.example.userservice.models.Token;
import com.example.userservice.models.User;
import com.example.userservice.services.IUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class UserController {
   private IUserService userService;
    public UserController(IUserService userService1) {
        this.userService = userService1;

    }
    @PostMapping("/signup")
    public UserDto signUp(@RequestBody SignUpRequestDto signUpRequestDto) {
        User user=userService.signUp(signUpRequestDto.getUsername(),
                signUpRequestDto.getEmail(),
                signUpRequestDto.getPassword());
        return User.from(user);

    }
    @PostMapping("/signin")
    public ResponseEntity<LoginResponseDto> signIn(@RequestBody LoginRequestDto loginRequestDto) {
        Token token = userService.signIn(loginRequestDto.getEmail(),
                loginRequestDto.getPassword());
        LoginResponseDto loginResponseDto=new LoginResponseDto();
        loginResponseDto.setMessage("Login successful");
        loginResponseDto.setToken(token.getToken());
        ResponseEntity response=ResponseEntity.ok(loginResponseDto);


        return response;

    }
    @PostMapping("/signout")
    public ResponseEntity<Void> signOut(@RequestBody LogoutRquestDto logoutRquestDto) {
        userService.logout(logoutRquestDto.getToken());
        return null;

    }
    @GetMapping("/{token}")
    public ResponseEntity<Boolean> validateToken(@PathVariable String token) {
        User user =userService.validateToken(token);
        ResponseEntity<Boolean> response;
        if(user==null){
            response=new  ResponseEntity<>(false,HttpStatus.UNAUTHORIZED);
            return response;
        }
   response=new  ResponseEntity<>(true,HttpStatus.OK);
        return  response;
    }
}
