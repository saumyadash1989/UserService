package com.example.userservice.security.models;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.springframework.security.core.GrantedAuthority;
@JsonDeserialize
public class CustomGrantedAuthority implements GrantedAuthority {
    public CustomGrantedAuthority(){

    }

    String authority;
    public CustomGrantedAuthority(String authority) {
        this.authority = authority;
    }
    @Override
    public String getAuthority() {
       return authority;
    }
}
