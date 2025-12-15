package com.springboot.finalproject.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChefDto {
    private Long id;
    @NotEmpty(message = "chef.name.notEmpty")
    private String name;
    @NotEmpty(message = "chef.spec.notEmpty")
    private String spec;
    @NotEmpty(message = "chef.logoPath.notEmpty")
    private String logoPath;
    @NotEmpty(message = "chef.faceLink.notEmpty")
    private String faceLink;
    @NotEmpty(message = "chef.tweLink.notEmpty")
    private String tweLink;
    @NotEmpty(message = "chef.instaLink.notEmpty")
    private String instaLink;
}
