package com.springboot.finalproject.Repo;

import com.springboot.finalproject.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDetailsRepo extends JpaRepository<UserDetails, Long> {
    @Query("select u from UserDetails u where u.user.id = :userId")
    UserDetails findByUserId(Long userId);
}
