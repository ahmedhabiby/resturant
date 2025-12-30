package com.springboot.finalproject.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.springboot.finalproject.model.Category;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDto implements Serializable {
    private Long id;
    @NotNull(message = "product.name.notNull")
    @NotEmpty(message = "product.name.notEmpty")
    private String name;
    @NotNull(message = "product.imagePath.notNull")
    @NotEmpty(message = "product.imagePath.notEmpty")
    private String image;
    @NotNull(message = "product.discount.notNull")
    @NotEmpty(message = "product.discount.notEmpty ")
    private String description;
    @NotNull(message = "product.price.notNull")
    private double price;
    private Category category;
}
