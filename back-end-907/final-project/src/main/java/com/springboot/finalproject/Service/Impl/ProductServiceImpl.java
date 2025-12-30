package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.Dto.ProductDto;
import com.springboot.finalproject.Repo.ProductRepo;
import com.springboot.finalproject.Service.ProductService;
import com.springboot.finalproject.controller.ProductVm.ResponseProductVm;
import com.springboot.finalproject.mapper.ProductMapper;
import com.springboot.finalproject.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;
    private final ProductRepo productRepo;

    @Autowired
    public ProductServiceImpl(ProductMapper productMapper, ProductRepo productRepo) {
        this.productMapper = productMapper;
        this.productRepo = productRepo;
    }
    @Override
    public ResponseProductVm getAllProducts(Long categoryId,int page,int size) {
        Pageable pageable=getPageable(page,size);

        return new ResponseProductVm(productRepo.findAllByCategoryId(categoryId,pageable).getContent().stream().map(productMapper::toDto).toList(),productRepo.findAllByCategoryId(categoryId,pageable).getTotalElements());
    }

    @Override
    public ProductDto saveProduct(ProductDto productDto) {
        if(Objects.nonNull(productDto.getId()))
            throw new IllegalArgumentException("Product ID Must be null");
        Product product = productMapper.toEntity(productDto);
        Product savedProduct = productRepo.save(product);
        return productMapper.toDto(savedProduct);
    }

    @Override
    public List<ProductDto> saveProducts(List<ProductDto> productDtos) {
        if (!productDtos.stream().allMatch(p -> p.getId() == null))
            throw new IllegalArgumentException("Product ID Must be null");
        return productMapper.toListDto(productRepo.saveAll(productMapper.toListEntity(productDtos)));
    }
    @Override
    public ProductDto updateProduct(ProductDto productDto) {
        if (Objects.isNull(productDto.getId()))
            throw new IllegalArgumentException("Product Not Found");
        Product product = productMapper.toEntity(productDto);
        Product savedProduct = productRepo.save(product);
        return productMapper.toDto(savedProduct);
    }
    @Override
    public List<ProductDto> updateProducts(List<ProductDto> productDtos) {
        if (productDtos.stream().allMatch(p -> p.getId() == null))
            throw new IllegalArgumentException("exception.general");

        return productMapper.toListDto(
                productRepo.saveAll(productMapper.toListEntity(productDtos))
        );
    }
    @Override
    public void deleteProduct(Long id) {
        if (productRepo.findById(id).isEmpty())
            throw new IllegalArgumentException("exception.general");

        productRepo.deleteById(id);
    }
    @Override
    public void deleteProducts(List<Long> ids) {
        if (ids.stream().anyMatch(id -> productRepo.findById(id).isEmpty()))
            throw new IllegalArgumentException("exception.general");

        productRepo.deleteAllById(ids);
    }

    @Override
    public ResponseProductVm getProducts(int page,int size) {
        Pageable pageable=getPageable(page,size);
        Page<Product> products=productRepo.findAllPages(pageable);
        return new ResponseProductVm( products.getContent().stream().map(productMapper::toDto).toList(),
                products.getTotalElements());
    }

    @Override
    public ResponseProductVm getProductsByName(String name,int page,int size) {
        Pageable pageable=getPageable(page,size);
        if(Objects.isNull(productRepo.findAllByName(name,pageable)))throw new IllegalArgumentException("exception.general");
        return new ResponseProductVm(productRepo.findAllByName(name,pageable).getContent().stream().map(productMapper::toDto).toList(),productRepo.findAllByName(name,pageable).getTotalElements());
    }

    @Override
    public Pageable getPageable(int page, int size) {
        if (page<1){
            throw new IllegalArgumentException("exception.general");
        }
        return PageRequest.of(page-1,size);
    }

    @Override
    public ProductDto getProductById(Long id) {
        Product product=productRepo.findById(id).get();
        return productMapper.toDto(productRepo.findById(id).get());
    }


}
