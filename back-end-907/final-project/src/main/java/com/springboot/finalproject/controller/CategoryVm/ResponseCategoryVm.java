package com.springboot.finalproject.controller.CategoryVm;

import com.springboot.finalproject.Dto.CategoryDto;
import com.springboot.finalproject.Dto.ProductDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class ResponseCategoryVm {
    long totalNumberOfCategories;
    List<CategoryDto> categories;

    public ResponseCategoryVm(List<CategoryDto> categories, long totalNumberOfCategories) {
        this.categories = categories;
        this.totalNumberOfCategories = totalNumberOfCategories;
    }

}
