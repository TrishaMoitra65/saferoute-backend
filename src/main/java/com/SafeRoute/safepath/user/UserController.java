package com.SafeRoute.safepath.user;

import com.SafeRoute.safepath.dto.LoginResponseDto;
import com.SafeRoute.safepath.dto.LoginRequestDto;
import com.SafeRoute.safepath.dto.UserDto;
import com.SafeRoute.safepath.dto.UserRegistrationDto;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;

    @Autowired
    public UserController (UserService userService){
        this.userService=userService;
    }
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegistrationDto userRegistrationDto){
        User newUser=userService.registerNewUser(userRegistrationDto);
        UserDto userDto = new UserDto();
        userDto.setId(newUser.getId());
        userDto.setName(newUser.getName());
        userDto.setEmail(newUser.getEmail());

        return new ResponseEntity<>(userDto , HttpStatus.CREATED);
    }

  @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginUser(@RequestBody LoginRequestDto loginRequestDto){
        String token =userService.loginExistingUser(loginRequestDto);
        return  ResponseEntity.ok(new LoginResponseDto(token));
    }
    @GetMapping("/me")
    public ResponseEntity<User> getUserProfile(Principal principal) {
        // The 'principal' object contains the logged-in user's email.
        User user = userService.getUserProfile(principal.getName());
        return ResponseEntity.ok(user);
    }
}
