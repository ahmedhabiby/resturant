package com.springboot.finalproject.customloaddata;

import com.springboot.finalproject.Dto.UserDto;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {
    private UserDto userDto;
    public CustomUserDetails(UserDto userDto) {
        this.userDto = userDto;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return userDto.getRole1s().stream().map(role->new SimpleGrantedAuthority("ROLE_"+role.getCode())).toList();
    }

    @Override
    public String getPassword() {
        return "{Bcrypt}"+userDto.getPassword();
    }

    @Override
    public String getUsername() {
        return userDto.getUsername();
    }
}
