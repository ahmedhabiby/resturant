package com.springboot.finalproject.customloaddata;

import com.springboot.finalproject.Dto.UserDto;
import com.springboot.finalproject.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class CustomUserDetailsService implements UserDetailsService {
    private UserService userService;
    @Autowired
    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
             UserDto userDto= userService.getUserByName(username);
             if(userDto==null)throw new UsernameNotFoundException("exception.general");
             return new CustomUserDetails(userDto);
    }
}
