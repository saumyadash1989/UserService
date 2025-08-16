package com.example.userservice.security.services;

import com.example.userservice.models.User;
import com.example.userservice.repositories.UserRepository;
import com.example.userservice.security.models.CustomeUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class CustomeUserDetailsService implements UserDetailsService {
       UserRepository  userRepository;
       public CustomeUserDetailsService(UserRepository userRepository) {
           this.userRepository = userRepository;
       }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      Optional<User>  optionalUser= userRepository.findByEmail(username);
      if(optionalUser.isEmpty()){
         throw new UsernameNotFoundException(username);

      }
      User user=optionalUser.get();
      return new CustomeUserDetails(user);

    }




}
