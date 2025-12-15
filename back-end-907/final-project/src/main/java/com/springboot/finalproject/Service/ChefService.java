package com.springboot.finalproject.Service;

import com.springboot.finalproject.Dto.ChefDto;
import com.springboot.finalproject.controller.ChefVm.ResponseChefVm;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ChefService {
    ResponseChefVm getAllChefs(int page,int size);
    Pageable getPageable(int page,int size);
}
