package com.springboot.finalproject.Repo;

import com.springboot.finalproject.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    @Query("select p from Product p where p.category.id = :categoryId")
    Page<Product> findAllByCategoryId(Long categoryId,Pageable pageable);
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Product> findAllByName(String name, Pageable pageable);
    @Query("select p from Product p")
    Page<Product> findAllPages(Pageable pageable);
    @Query("select p from Product p where p.id in :productIds")
    List<Product> findAll(List<Long> productIds);

}
