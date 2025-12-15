package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.Dto.RoleDto;
import com.springboot.finalproject.Dto.UserDto;
import com.springboot.finalproject.Service.AuthService;
import com.springboot.finalproject.Service.RoleService;
import com.springboot.finalproject.Service.UserService;
import com.springboot.finalproject.mapper.RoleMapper;
import com.springboot.finalproject.mapper.UserMapper;
import com.springboot.finalproject.model.Role1;
import com.springboot.finalproject.security.LoginVm.RequestLogin;
import com.springboot.finalproject.security.LoginVm.ResponseLogin;
import com.springboot.finalproject.security.SignupVm.RequestSignup;
import com.springboot.finalproject.security.SignupVm.ResponseSignup;
import com.springboot.finalproject.security.TokenHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class AuthServiceImpl implements AuthService {
    private TokenHandler tokenHandler;
    private final UserService userService;

    @Autowired
    public AuthServiceImpl(TokenHandler tokenHandler, UserService userService) {
        this.tokenHandler = tokenHandler;
        this.userService = userService;

    }

    @Override
    public ResponseLogin login(RequestLogin requestLogin) {
        UserDto userDto=userService.getUserByName(requestLogin.getUsername());
        if(!(Objects.equals(userDto.getPassword(), requestLogin.getPassword()))) throw  new BadCredentialsException("exception.badCredentials");
        return new ResponseLogin(tokenHandler.createToken(userDto));
    }

    @Override
    public ResponseSignup signup(RequestSignup requestSignup) {
        UserDto userDto=new UserDto();
        userDto.setUsername(requestSignup.getUsername());
        userDto.setPassword(requestSignup.getPassword());
        userService.saveUser(userDto);
        return new ResponseSignup(tokenHandler.createToken(userDto));
    }

}
