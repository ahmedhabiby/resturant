package com.springboot.finalproject.Service;

import com.springboot.finalproject.Dto.CategoryDto;
import com.springboot.finalproject.controller.CategoryVm.ResponseCategoryVm;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {
    ResponseCategoryVm getAllCategories();
    List<CategoryDto> saveCategories(List<CategoryDto> categoryDtos);
    CategoryDto SaveCategory(CategoryDto categoryDto);
    CategoryDto updateCategory(CategoryDto categoryDto);
    List<CategoryDto> updateCategories(List<CategoryDto> categoryDtos);
    void deleteCategory(Long id);
    void deleteCategories(List<Long> ids);
    CategoryDto getCategoryById(Long id);
}
