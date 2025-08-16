package com.example.userservice.services;

import com.example.userservice.models.Token;
import com.example.userservice.models.User;
import com.example.userservice.repositories.TokenRepository;
import com.example.userservice.repositories.UserRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final TokenRepository tokenRepository;
    public UserServiceImpl(UserRepository userRepository,BCryptPasswordEncoder bCryptPasswordEncoder,TokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.tokenRepository = tokenRepository;
    }
    @Override
    public User signUp(String username, String email, String password) {
        User user = new User();
        user.setEmail(email);
        user.setPassword(bCryptPasswordEncoder.encode(password));
        user.setName(username);
   return userRepository.save(user);

    }

    @Override
    public Token signIn(String email, String password) {
       Optional<User> userOptional = userRepository.findByEmail(email);
       if (userOptional.isEmpty()) {
           return null;

       }
       User user = userOptional.get();
      if(! bCryptPasswordEncoder.matches(password, user.getPassword())){
          return null;

      }
      Token token = new Token();
      token.setUser(user);
      token.setToken(RandomStringUtils.randomAlphanumeric(128));
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 30);
        Date date = calendar.getTime();
        token.setExpiryDate(date);
        return tokenRepository.save(token);

    }

    @Override
    public void   logout(String token) {
       Optional<Token>  logoutToken = tokenRepository.findByTokenAndDeleteStatusAndExpiryDateGreaterThan(token,0,new Date());
       if (logoutToken.isEmpty()) {
           return ;
       }
       Token loggedToken = logoutToken.get();
       loggedToken.setExpiryDate(new Date());

       tokenRepository.save(loggedToken);
    }

    @Override
    public User validateToken(String token ) {
        Optional<Token> optionalToken =tokenRepository.findByTokenAndDeleteStatusAndExpiryDateGreaterThan(token ,0,new Date());
        if(optionalToken.isEmpty()) {
            return null;
        }

       Token validate =optionalToken.get();
//        if(validate.getExpireDate().after(new Date())) {
//            return validate.getUser();
//        }
        return validate.getUser();
    }
}
