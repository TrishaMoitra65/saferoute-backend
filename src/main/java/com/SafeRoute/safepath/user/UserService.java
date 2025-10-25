package com.SafeRoute.safepath.user;

import com.SafeRoute.safepath.dto.LoginRequestDto;
import com.SafeRoute.safepath.dto.UserRegistrationDto;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;

import java.util.Date;

@Service
public class UserService {
    private PasswordEncoder passwordEncoder;
    private UserRepo userRepo;
    private final SecretKey jwtSecretKey;


  @Autowired
     public UserService(UserRepo userRepo,PasswordEncoder passwordEncoder,SecretKey jwtSecretKey){
         this.userRepo= userRepo;
         this.passwordEncoder=passwordEncoder;
         this.jwtSecretKey =jwtSecretKey;
     }

     public User registerNewUser(UserRegistrationDto userRegistrationDto){
      if(userRepo.findByEmail(userRegistrationDto.getEmail()).isPresent()) {
          throw new IllegalStateException("Email already in use");
      }
      User user = new User();
      user.setName(userRegistrationDto.getName());
      user.setEmail(userRegistrationDto.getEmail());
      user.setPassword(passwordEncoder.encode(userRegistrationDto.getPassword()));


         return userRepo.save(user);
  }

  public String loginExistingUser(LoginRequestDto loginResquestDto){
      User user=userRepo.findByEmail(loginResquestDto.getEmail()).orElseThrow(()->new RuntimeException("Invalid credentials"));
      if(!passwordEncoder.matches(loginResquestDto.getPassword(), user.getPassword())){
          throw new RuntimeException("Invalid email or password");
      }
      return Jwts.builder().
              setSubject(user.getEmail()).
              setIssuedAt(new Date()).
              setExpiration(new Date(System.currentTimeMillis()+ 1000 *60 *60 *24))
              .signWith(SignatureAlgorithm.HS256,jwtSecretKey).compact();



  }
  // In your UserService.java
public User getUserProfile(String email) {
    return userRepo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
}
}
