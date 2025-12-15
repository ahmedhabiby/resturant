package com.springboot.finalproject.Repo;

import com.springboot.finalproject.model.User1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User1, Long> {
    @Query("SELECT u FROM User1 u WHERE u.username = :username")
    User1 findByUsername(String username);
}
