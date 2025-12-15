package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.Dto.ChefDto;
import com.springboot.finalproject.Repo.ChefRepo;
import com.springboot.finalproject.Service.ChefService;
import com.springboot.finalproject.controller.ChefVm.ResponseChefVm;
import com.springboot.finalproject.mapper.ChefMapper;
import com.springboot.finalproject.model.Chef;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefServiceImpl implements ChefService {

    private final ChefRepo chefRepo;
    private final ChefMapper chefMapper;

    @Autowired
    public ChefServiceImpl(ChefRepo chefRepo, ChefMapper chefMapper) {
        this.chefRepo = chefRepo;
        this.chefMapper = chefMapper;
    }
    @Override
    public ResponseChefVm getAllChefs(int page, int size) {
        Pageable pageable=getPageable(page,size);
        Page<Chef> chefs=chefRepo.findAll(pageable);
        List<ChefDto> chefDtos=chefMapper.toListDto(chefs.getContent());
       return new ResponseChefVm(chefs.getTotalElements(),chefDtos);
    }

    @Override
    public Pageable getPageable(int page, int size) {
        if (page < 1) throw new IllegalArgumentException("exception.general");
        return PageRequest.of(page - 1, size);
    }

}
