package com.springboot.finalproject.Repo;

import com.springboot.finalproject.model.Chef;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ChefRepo extends JpaRepository<Chef, Long> {
    @Query("select c from Chef c")
    Page<Chef> findAll(Pageable pageable);
}
