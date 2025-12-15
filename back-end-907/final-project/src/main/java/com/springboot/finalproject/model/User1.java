package com.springboot.finalproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class User1 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    @OneToOne(mappedBy = "user",fetch = FetchType.EAGER)
    private UserDetails userDetails;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_role", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
    private List<Role1> role1s;
    @OneToMany(mappedBy = "user",fetch = FetchType.EAGER)
    private List<ContactInfo> contactInfos;

    @OneToMany(mappedBy = "user",fetch = FetchType.EAGER)
    private List<Order1> orders;

}
