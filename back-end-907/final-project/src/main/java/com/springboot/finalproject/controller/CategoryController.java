package com.springboot.finalproject.controller;

import com.springboot.finalproject.Dto.CategoryDto;
import com.springboot.finalproject.Service.CategoryService;
import com.springboot.finalproject.controller.CategoryVm.ResponseCategoryVm;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@Tag(
        name = "Category Controller",
        description = "Category Controller That Manges All APIs"
)
public class CategoryController {
    private final CategoryService  categoryService;

    @Autowired
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/save/category")
    public ResponseEntity<CategoryDto> saveCategory(@RequestBody @Valid CategoryDto categoryDto) throws URISyntaxException {
        return ResponseEntity.created(new URI("/save/category")).body(categoryService.SaveCategory(categoryDto));
    }
    @PostMapping("/save/categories")
    public ResponseEntity<List<CategoryDto>> saveCategories(@RequestBody @Valid List<CategoryDto> categoryDtos) throws URISyntaxException {
       return ResponseEntity.created(new URI("/save/categories")).body(categoryService.saveCategories(categoryDtos));
    }
    @GetMapping("/get/categories")
    public ResponseEntity<ResponseCategoryVm> getAllCategories(){
return ResponseEntity.ok(categoryService.getAllCategories());
    }
    @PutMapping("/update/category")
    public ResponseEntity<CategoryDto> updateCategory(@RequestBody @Valid CategoryDto categoryDto){
        return ResponseEntity.ok(categoryService.updateCategory(categoryDto));
    }
    @PutMapping("/update/categories")
    public ResponseEntity<List<CategoryDto>> updateCategories(@RequestBody @Valid List<CategoryDto> categoryDtos){
        return ResponseEntity.ok(categoryService.updateCategories(categoryDtos));
    }
    @DeleteMapping("/delete/category")
    public ResponseEntity<Void> deleteCategory(@RequestParam @Valid Long id){
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
    @DeleteMapping("/delete/categories")
    public ResponseEntity<Void> deleteCategories(@RequestParam @Valid List<Long> ids){
        categoryService.deleteCategories(ids);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/get/category/{id}")
    public ResponseEntity<CategoryDto> getCategoryById(@PathVariable Long id){
        return ResponseEntity.ok(categoryService.getCategoryById(id));
    }
}
