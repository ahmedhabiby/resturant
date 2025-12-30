package com.springboot.finalproject.Repo;

import com.springboot.finalproject.Dto.OrderDto;
import com.springboot.finalproject.model.Order1;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Repository
public interface OrderRepo extends JpaRepository<Order1, Long> {
    @Query("select o from Order1 o where o.user.id = :userId")
    Page<Order1> getOrdersByUserId(Long userId,Pageable pageable);
    @Query("select o from Order1 o where o.createdAt between :startDate and :endDate and o.user.id = :userId")
    Page<Order1> getOrdersFromDateToDate(LocalDateTime startDate, LocalDateTime endDate, Long userId,Pageable pageable);
    @Query("select o from Order1 o where o.user.id = :userId order by o.createdAt asc")
    Page <Order1> getOrdersByUserIdByAscending1(Long userId,Pageable pageable);
    @Query("select o from Order1 o where o.user.id = :userId order by o.createdAt desc ")
    Page <Order1> getOrdersByUserIdByDescending1(Long userId,Pageable pageable);
    @Query("select o from Order1 o where o.user.id = :userId order by o.updatedAt asc")
    Page <Order1> getOrdersByUserIdByAscending2(Long userId,Pageable pageable);
    @Query("select o from Order1 o where o.user.id = :userId order by o.updatedAt desc ")
    Page <Order1> getOrdersByUserIdByDescending2(Long userId,Pageable pageable);


}
