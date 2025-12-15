package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.Dto.CategoryDto;
import com.springboot.finalproject.Repo.CategoryRepo;
import com.springboot.finalproject.Service.CategoryService;
import com.springboot.finalproject.controller.CategoryVm.ResponseCategoryVm;
import com.springboot.finalproject.mapper.CategoryMapper;
import com.springboot.finalproject.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryMapper categoryMapper;
    private final CategoryRepo categoryRepo;
    @Autowired
    public CategoryServiceImpl(CategoryMapper categoryMapper, CategoryRepo categoryRepo) {
        this.categoryMapper = categoryMapper;
        this.categoryRepo = categoryRepo;
    }
    @Override
    public ResponseCategoryVm getAllCategories() {
      return new ResponseCategoryVm(categoryMapper.toListDto(categoryRepo.findAll()),categoryRepo.count());
    }

    @Override
    public List<CategoryDto> saveCategories(List<CategoryDto> categoryDtos) {
        if (!categoryDtos.stream().allMatch(p -> p.getId() == null))
            throw new IllegalArgumentException("exception.general");
        return categoryMapper.toListDto(categoryRepo.saveAll(categoryMapper.toListEntity(categoryDtos)));
    }

    @Override
    public CategoryDto SaveCategory(CategoryDto categoryDto) {
        if(Objects.nonNull(categoryDto.getId()))
            throw new IllegalArgumentException("exception.general");
        Category category = categoryMapper.toEntity(categoryDto);
        Category savedCategory = categoryRepo.save(category);
        return categoryMapper.toDto(savedCategory);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto) {
        if(Objects.isNull(categoryDto.getId())) throw
        new IllegalArgumentException("exception.general");
        Category category = categoryMapper.toEntity(categoryDto);
        Category savedCategory = categoryRepo.save(category);
        return categoryMapper.toDto(savedCategory);
    }

    @Override
    public List<CategoryDto> updateCategories(List<CategoryDto> categoryDtos) {
        if (categoryDtos.stream().allMatch(p -> p.getId() == null))
            throw new IllegalArgumentException("exception.general");
        return categoryMapper.toListDto(categoryRepo.saveAll(categoryMapper.toListEntity(categoryDtos)));
    }

    @Override
    public void deleteCategory(Long id) {
        if(categoryRepo.findById(id).isEmpty())
            throw new IllegalArgumentException("exception.general");
        categoryRepo.deleteById(id);
    }

    @Override
    public void deleteCategories(List<Long> ids) {
        if(ids.stream().anyMatch(id -> categoryRepo.findById(id).isEmpty()))
            throw new IllegalArgumentException("exception.general");
        categoryRepo.deleteAllById(ids);
    }

    @Override
    public CategoryDto getCategoryById(Long id) {
        if(categoryRepo.findById(id).isEmpty())
            throw new IllegalArgumentException("exception.general");
        return categoryMapper.toDto(categoryRepo.findById(id).get());
    }


}
