package com.springboot.finalproject.mapper;

import com.springboot.finalproject.Dto.ProductDto;
import com.springboot.finalproject.Dto.RoleDto;
import com.springboot.finalproject.model.Product;
import com.springboot.finalproject.model.Role1;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    Role1 toEntity(RoleDto roleDto);
    RoleDto toDto(Role1 role);
    List<Role1> toListEntity(List<RoleDto> roleDtos);
    List<RoleDto> toListDto(List<Role1> roles);
}
