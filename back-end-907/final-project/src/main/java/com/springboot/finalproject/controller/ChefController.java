package com.springboot.finalproject.controller;

import com.springboot.finalproject.Dto.ChefDto;
import com.springboot.finalproject.Service.ChefService;
import com.springboot.finalproject.controller.ChefVm.ResponseChefVm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@CrossOrigin(origins = "http://localhost:4200")
public class ChefController {
    private final ChefService chefService;

    @Autowired
    public ChefController(ChefService chefService) {
        this.chefService = chefService;
    }

    @GetMapping("/chefs")
    public ResponseEntity<ResponseChefVm> getAllChefs(@RequestParam int page, @RequestParam int size) {
        return ResponseEntity.ok(chefService.getAllChefs(page,size));
    }

}
