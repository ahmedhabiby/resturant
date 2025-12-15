package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.Dto.ContactInfoDto;
import com.springboot.finalproject.Dto.UserDto;
import com.springboot.finalproject.Repo.ContactInfoRepo;
import com.springboot.finalproject.Service.ContactInfoService;
import com.springboot.finalproject.Service.UserService;
import com.springboot.finalproject.mapper.ContactInfoMapper;
import com.springboot.finalproject.mapper.UserMapper;
import com.springboot.finalproject.model.ContactInfo;
import com.springboot.finalproject.model.User1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ContactInfoServiceImpl implements ContactInfoService {
    private final UserMapper userMapper;
    private ContactInfoRepo contactInfoRepo;
    private ContactInfoMapper contactInfoMapper;
    private UserService userService;

    @Autowired
    public ContactInfoServiceImpl( ContactInfoRepo contactInfoRepo, ContactInfoMapper contactInfoMapper, UserService userService, UserMapper userMapper) {
        this.contactInfoRepo = contactInfoRepo;
        this.contactInfoMapper = contactInfoMapper;
        this.userService = userService;
        this.userMapper = userMapper;
    }
    @Override
    public ContactInfoDto saveContactInfo(ContactInfoDto contactInfoDto) {

        if(Objects.nonNull(contactInfoDto.getId())) throw new IllegalArgumentException("exception.general");
        Authentication authentication =SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserDto userDto=userService.getUserByName(username);
        User1 user=userMapper.toEntity(userDto);
        ContactInfo contactInfo=contactInfoMapper.toEntity(contactInfoDto);
        contactInfo.setUser(user);
        return contactInfoMapper.toDto(contactInfoRepo.save(contactInfo));
    }

    @Override
    public List<ContactInfoDto> getAllContacts() {
        return contactInfoMapper.toListDto(contactInfoRepo.findAll());
    }

    @Override
    public List<ContactInfoDto> getContactsByUserId() {

        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserDto userDto=userService.getUserByName(username);
        User1 user=userMapper.toEntity(userDto);
        Long userId=user.getId();
        List<ContactInfo> contactInfos=contactInfoRepo.findByUserId(userId);
        return contactInfoMapper.toListDto(contactInfos);
    }

    @Override
    public ContactInfoDto setRepliedMessage(long id, String message) {
        ContactInfo contactInfo=contactInfoRepo.findById(id).get();
        contactInfo.setReplayedMessage(message);
        return contactInfoMapper.toDto(contactInfoRepo.save(contactInfo));
    }
}
