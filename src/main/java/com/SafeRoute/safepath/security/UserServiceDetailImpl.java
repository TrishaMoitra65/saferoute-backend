// package com.SafeRoute.safepath.security;

// import com.SafeRoute.safepath.user.User;
// import com.SafeRoute.safepath.user.UserRepo;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.core.userdetails.UsernameNotFoundException;
// import org.springframework.stereotype.Service;
// import java.util.Collections;

// import java.util.ArrayList;

// @Service
// public class userServiceDetailimpl implements UserDetailsService {
//     private UserRepo userRepo;

//     @Autowired
//     public userServiceDetailimpl(UserRepo userRepo){
//         this.userRepo=userRepo;
//     }

//     public  UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{

//         User user = userRepo.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("User not found with email "  + username));
//         return new org.springframework.security.core.userdetails.User(
//                 user.getEmail(),
//                 user.getPassword(),
//                 new ArrayList<>()

//                  Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
//         );
//     }
// }


// File: src/main/java/com/SafeRoute/safepath/security/UserServiceDetailImpl.java
package com.SafeRoute.safepath.security;

import com.SafeRoute.safepath.user.User;
import com.SafeRoute.safepath.user.UserRepo;
import org.springframework.security.core.authority.SimpleGrantedAuthority; // <-- Import this
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections; // <-- Import this

@Service
public class UserServiceDetailImpl implements UserDetailsService {

    private final UserRepo userRepo;

    public UserServiceDetailImpl(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));
        
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                // --- ADD THIS LINE ---
                // Grant a default "USER" role to every user
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
                // -------------------
        );
    }
}