package com.springboot.finalproject.Repo;

import com.springboot.finalproject.model.Order1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends JpaRepository<Order1, Long> {
}
