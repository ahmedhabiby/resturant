package com.springboot.finalproject.controller.ChefVm;

import com.springboot.finalproject.Dto.ChefDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
public class ResponseChefVm {
    private long totalNumberOfChefs;
    private List<ChefDto> chefs;
}
