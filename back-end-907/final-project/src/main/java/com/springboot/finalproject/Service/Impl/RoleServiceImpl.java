package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.Dto.RoleDto;
import com.springboot.finalproject.Repo.RoleRepo;
import com.springboot.finalproject.Service.RoleService;
import com.springboot.finalproject.mapper.RoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class RoleServiceImpl implements RoleService {
private final RoleRepo roleRepo;
private final RoleMapper roleMapper;

    @Autowired
    public RoleServiceImpl(RoleRepo roleRepo, RoleMapper roleMapper) {
        this.roleRepo = roleRepo;
        this.roleMapper = roleMapper;
    }
    @Override
    public RoleDto getRoleByCode(String code) {
        if(Objects.isNull(roleRepo.findRole1ByCode(code)))throw new IllegalArgumentException("exception.general");
        return roleMapper.toDto(roleRepo.findRole1ByCode(code));
    }
}
