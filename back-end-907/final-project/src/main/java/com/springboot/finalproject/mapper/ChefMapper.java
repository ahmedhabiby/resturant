package com.springboot.finalproject.mapper;

import com.springboot.finalproject.Dto.ChefDto;
import com.springboot.finalproject.model.Chef;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChefMapper {
    Chef toEntity(ChefDto chefDto);
    ChefDto toDto(Chef chef);
    List<Chef> toListEntity(List<ChefDto> chefDtoList);
    List<ChefDto> toListDto(List<Chef> chefs);
}
