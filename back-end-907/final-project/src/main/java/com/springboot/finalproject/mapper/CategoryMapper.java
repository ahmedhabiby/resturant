package com.springboot.finalproject.mapper;

import com.springboot.finalproject.Dto.CategoryDto;
import com.springboot.finalproject.model.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category toEntity(CategoryDto categoryDto);
    CategoryDto toDto(Category category);
       List<Category>  toListEntity(List<CategoryDto> categoryDtos);
       List<CategoryDto> toListDto(List<Category> categories);
}
