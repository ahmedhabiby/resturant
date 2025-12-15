package com.springboot.finalproject.Service;

import com.springboot.finalproject.Dto.ProductDto;
import com.springboot.finalproject.controller.ProductVm.ResponseProductVm;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    ResponseProductVm getAllProducts(Long categoryId,int page,int size);
    ProductDto saveProduct(ProductDto productDto);
    List<ProductDto> saveProducts(List<ProductDto> productDtos);
    ProductDto updateProduct(ProductDto productDto);
    List<ProductDto> updateProducts(List<ProductDto> productDtos);
    void deleteProduct(Long id);
    void deleteProducts(List<Long> ids);
    ResponseProductVm getProducts(int page, int size);
    ResponseProductVm getProductsByName(String name,int page,int size);
    Pageable getPageable(int page, int size);
    ProductDto getProductById(Long id);

}
