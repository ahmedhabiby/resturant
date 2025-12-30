package com.springboot.finalproject.controller;

import com.springboot.finalproject.Dto.ContactInfoDto;
import com.springboot.finalproject.Service.ContactInfoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@Tag(
        name = "ContactInfo Controller",
        description = "ContactInfo Controller That Manges All APIs"
)
public class ContactInfoController {
    private ContactInfoService contactInfoService;

    @Autowired
    public ContactInfoController(ContactInfoService contactInfoService) {
        this.contactInfoService = contactInfoService;
    }

    @PostMapping("/saveContact")
    public ResponseEntity<ContactInfoDto> saveContactInfo(@RequestBody @Valid ContactInfoDto contactInfoDto) throws URISyntaxException {
        return ResponseEntity.created(new URI("/saveContact"))
                .body(contactInfoService.saveContactInfo(contactInfoDto));
    }
    @GetMapping("/getAllContact")
    public ResponseEntity<List<ContactInfoDto>> getAllContacts(){
        return ResponseEntity.ok().body(contactInfoService.getAllContacts());
    }
    @GetMapping("/getContactForLoginUser")
    public ResponseEntity<List<ContactInfoDto>> getContactForLoginUser(){
        return ResponseEntity.ok().body(contactInfoService.getContactsByUserId());
    }
    @PutMapping("/saveRepliedMessage")
    public ResponseEntity<ContactInfoDto> setRepliedMessage(@RequestParam long id,@RequestParam String message){
        return ResponseEntity.ok().body(contactInfoService.setRepliedMessage(id,message));
    }
}
