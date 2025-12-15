package com.springboot.finalproject.Dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.springboot.finalproject.model.Product;
import com.springboot.finalproject.model.User1;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderDto {
    private Long id;
    @NotEmpty(message = "order.code.notEmpty")
    private String code;
    @NotEmpty(message = "order.totalPrice.notEmpty")
    private double totalPrice;
    @NotEmpty(message = "order.totalNumber.notEmpty")
    private double totalNumber;
    @JsonIgnore
    private List<Product> products;
    private User1 user1;
}
