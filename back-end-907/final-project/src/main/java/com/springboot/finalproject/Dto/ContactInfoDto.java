package com.springboot.finalproject.Dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContactInfoDto {
    private Long id;
    @NotEmpty(message = "contactInfo.email.notEmpty")
    private String email;
    @NotEmpty(message = "contactInfo.name.notEmpty")
    private String name;
    @NotEmpty(message = "contactInfo.subject.notEmpty")
    private String subject;
    @NotEmpty(message = "contactInfo.message.notEmpty")
    private String message;
    @NotEmpty(message = "contactInfo.message.notEmpty")
    private String replayedMessage;
}
