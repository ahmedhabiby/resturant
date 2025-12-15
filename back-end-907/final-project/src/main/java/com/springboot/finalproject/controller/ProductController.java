package com.springboot.finalproject.controller;

import com.springboot.finalproject.Dto.ProductDto;
import com.springboot.finalproject.Repo.ProductRepo;
import com.springboot.finalproject.Service.ProductService;
import com.springboot.finalproject.controller.ProductVm.ResponseProductVm;
import com.springboot.finalproject.model.Product;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {
    private final ProductService productService;
    private final ProductRepo productRepo;

    @Autowired
    public ProductController(ProductService productService, ProductRepo productRepo) {
        this.productService = productService;
        this.productRepo = productRepo;
    }

    @PostMapping("/save/product")
    public ResponseEntity<ProductDto> saveProduct(@RequestBody @Valid ProductDto productDto) throws URISyntaxException {
    return ResponseEntity.created(new URI("/save/product")).body(productService.saveProduct(productDto))   ; }
    @PostMapping("/save/products")
    public ResponseEntity<List<ProductDto>> saveProducts(@RequestBody @Valid List<ProductDto> productDtos) throws URISyntaxException {
    return ResponseEntity.created(new URI("/save/products")).body(productService.saveProducts(productDtos));
    }
    @GetMapping("/get/products/{categoryId}")
    public ResponseEntity<ResponseProductVm> getAllProducts(@PathVariable Long categoryId,int page, int size){
    return ResponseEntity.ok(productService.getAllProducts(categoryId,page,size));
    }
    @PutMapping("/update/product")
    public ResponseEntity<ProductDto> updateProduct(@RequestBody @Valid ProductDto productDto){
        return ResponseEntity.ok(productService.updateProduct(productDto));
    }

    @PutMapping("/update/products")
    public ResponseEntity<List<ProductDto>> updateProducts(@RequestBody @Valid List<ProductDto> productDtos){
        return ResponseEntity.ok(productService.updateProducts(productDtos));
    }

    @DeleteMapping("/delete/product")
    public ResponseEntity<Void> deleteProduct(@RequestParam @Valid Long id){ 
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/delete/products")
    public ResponseEntity<Void> deleteProducts(@RequestParam @Valid List<Long> ids){
        productService.deleteProducts(ids);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/get/products")
    public ResponseEntity<ResponseProductVm> getAllProducts(@RequestParam int page, @RequestParam int size){

        return ResponseEntity.ok(productService.getProducts(page,size));
    }

    @GetMapping("/get/product/{name}")
    public ResponseEntity<ResponseProductVm> getProductsByName(@PathVariable String name,@RequestParam int page, @RequestParam int size){
        return ResponseEntity.ok(productService.getProductsByName(name,page,size));
    }
    @GetMapping("/get/product")
    public ResponseEntity<ProductDto> getProductById(@RequestParam Long id){
        return ResponseEntity.ok(productService.getProductById(id));
    }
}
