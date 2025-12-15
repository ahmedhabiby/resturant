package com.springboot.finalproject.Repo;

import com.springboot.finalproject.model.ContactInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactInfoRepo extends JpaRepository<ContactInfo, Long> {
    @Query("select c from ContactInfo c where c.user.id = :userId")
    List<ContactInfo> findByUserId(Long userId);
}
