package com.springboot.finalproject.Dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.springboot.finalproject.model.ContactInfo;
import com.springboot.finalproject.model.Order1;
import com.springboot.finalproject.model.Role1;
import com.springboot.finalproject.model.UserDetails;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDto {

    private Long id;

    @NotNull(message = "user.username.notNull")
    @NotEmpty(message = "user.username.notEmpty")
    private String username;

    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$",
            message = "user.password.invalid"
    )
    private String password;

    private UserDetails userDetails;
    @JsonIgnore
    private List<Role1> role1s;
    private List<ContactInfo> contactInfos;
    private List<Order1> orders;

}
