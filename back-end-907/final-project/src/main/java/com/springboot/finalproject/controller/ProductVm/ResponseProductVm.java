package com.springboot.finalproject.controller.ProductVm;

import com.springboot.finalproject.Dto.ProductDto;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Setter
@Getter
public class ResponseProductVm implements Serializable {
    long totalNumberOfProducts;
    List<ProductDto> products;

    public ResponseProductVm(List<ProductDto> products, long totalNumberOfProducts) {
        this.products = products;
        this.totalNumberOfProducts = totalNumberOfProducts;
    }

}
