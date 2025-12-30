package com.springboot.finalproject.Dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.springboot.finalproject.model.User1;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDetailsDto {

    private Long id;

    @NotNull(message = "validation.age.notNull")
    private Integer age; // Changed to Integer to allow null checks (int cannot be null)

    @NotNull(message = "validation.phone.notNull")
    private Integer phoneNumber; // Changed to Integer for null checks

    @NotNull(message = "validation.address.notNull")
    private String address;
    @JsonIgnore
    private User1 user;
}