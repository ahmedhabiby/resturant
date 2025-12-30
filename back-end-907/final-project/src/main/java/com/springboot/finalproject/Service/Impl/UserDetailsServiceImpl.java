package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.Dto.UserDetailsDto;
import com.springboot.finalproject.Dto.UserDto;
import com.springboot.finalproject.Repo.UserDetailsRepo;
import com.springboot.finalproject.Service.UserDetailsService;
import com.springboot.finalproject.Service.UserService;
import com.springboot.finalproject.mapper.UserDetailsMapper;
import com.springboot.finalproject.mapper.UserMapper;
import com.springboot.finalproject.model.User1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserService userService;
    private final UserDetailsRepo userDetailsRepo;
    private final UserMapper userMapper;
    private final UserDetailsMapper userDetailsMapper;

    @Autowired
    public UserDetailsServiceImpl(UserService userService, UserDetailsRepo userDetailsRepo, UserMapper userMapper, UserDetailsMapper userDetailsMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
        this.userDetailsRepo = userDetailsRepo;
        this.userDetailsMapper = userDetailsMapper;
    }


    @Override
    public UserDetailsDto saveUserDetails(UserDetailsDto userDetailsDto) {
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String name=authentication.getName();
        UserDto userDto=userService.getUserByName(name);
        User1 user=userMapper.toEntity(userDto);
        userDetailsDto.setUser(user);
        return userDetailsMapper.toDto( userDetailsRepo.save(userDetailsMapper.toEntity(userDetailsDto)));
    }

    @Override
    public UserDetailsDto getUserDetailsByUserId() {
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String name=authentication.getName();
        UserDto userDto=userService.getUserByName(name);
        User1 user=userMapper.toEntity(userDto);
        Long userId=user.getId();
        return userDetailsMapper.toDto(userDetailsRepo.findByUserId(userId));
    }
}
