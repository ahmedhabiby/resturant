package com.springboot.finalproject.mapper;

import com.springboot.finalproject.Dto.ProductDto;
import com.springboot.finalproject.model.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toEntity(ProductDto productDto);
    ProductDto toDto(Product product);
    List<Product> toListEntity(List<ProductDto> productDtos);
    List<ProductDto> toListDto(List<Product> products);

}
