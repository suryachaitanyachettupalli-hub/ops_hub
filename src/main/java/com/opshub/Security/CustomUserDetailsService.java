package com.opshub.Security;

import com.opshub.Entity.User;
import com.opshub.Service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserService userService;
    public CustomUserDetailsService(UserService userService){
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user;
        try{
            user = userService.getUserByEmail(username);
        }catch(Exception e){
            throw new UsernameNotFoundException("User not found ",e);
        }
        return new CustomUserDetails(user);
    }
}
