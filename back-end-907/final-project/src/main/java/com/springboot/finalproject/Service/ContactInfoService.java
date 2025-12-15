package com.springboot.finalproject.Service;

import com.springboot.finalproject.Dto.ContactInfoDto;

import java.util.List;

public interface ContactInfoService {
    ContactInfoDto saveContactInfo(ContactInfoDto contactInfoDto);
    List<ContactInfoDto> getAllContacts();
    List<ContactInfoDto> getContactsByUserId();
    ContactInfoDto setRepliedMessage(long id,String message);
}
