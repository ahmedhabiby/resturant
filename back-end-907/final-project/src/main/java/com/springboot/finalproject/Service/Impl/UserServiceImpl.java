package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.Dto.RoleDto;
import com.springboot.finalproject.Dto.UserDto;
import com.springboot.finalproject.Repo.UserRepo;
import com.springboot.finalproject.Service.RoleService;
import com.springboot.finalproject.Service.UserService;
import com.springboot.finalproject.mapper.RoleMapper;
import com.springboot.finalproject.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;
    private final UserMapper userMapper;
    private final RoleService roleService;
    private final RoleMapper roleMapper;

    @Autowired
    public UserServiceImpl(UserRepo userRepo, UserMapper userMapper, RoleService roleService, RoleMapper roleMapper) {
        this.userRepo = userRepo;
        this.userMapper = userMapper;
        this.roleService = roleService;
        this.roleMapper = roleMapper;
    }
    @Override
    public void saveUser(UserDto userDto) {
        RoleDto roleDto= roleService.getRoleByCode("USER");
        userDto.setRole1s(roleMapper.toListEntity(List.of(roleDto)));
        userRepo.save(userMapper.toEntity(userDto));
    }

    @Override
    public UserDto getUserByName(String username) {
        if(userRepo.findByUsername(username)==null)throw new IllegalArgumentException("exception.general");
        return userMapper.toDto(userRepo.findByUsername(username));
    }
}
