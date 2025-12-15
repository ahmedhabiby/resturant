package com.springboot.finalproject.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.springboot.finalproject.model.Product;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CategoryDto {
    private Long id;

    @NotEmpty(message = "category.name.notEmpty")
    @NotNull(message = "category.name.notNull")
    private String name;

    @NotEmpty(message = "category.logo.notEmpty")
    @NotNull(message = "category.logo.notNull")
    private String logo;

    @NotEmpty(message = "category.flag.notEmpty")
    @NotNull(message = "category.flag.notNull")
    private String flag;


}
