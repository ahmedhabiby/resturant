package com.springboot.finalproject.Repo;

import com.springboot.finalproject.model.Role1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepo extends JpaRepository<Role1, Long> {
    @Query("SELECT r FROM Role1 r WHERE r.code = :code")
    Role1 findRole1ByCode(String code);
}
