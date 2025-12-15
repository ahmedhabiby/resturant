package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.exception.CustomException;
import com.springboot.finalproject.exception.ExceptionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class ResourceBundleException {
    private final CustomException customException;
    @Autowired
    public ResourceBundleException(CustomException customException) {
        this.customException = customException;
    }
    public String getMessageEn(String key){
        return customException.messageSource().getMessage(key, null, new Locale("en"));
    }
    public String getMessageAr(String key){
        return customException.messageSource().getMessage(key, null, new Locale("ar"));
    }
    public ExceptionResponse getMessage(String key){
        return new ExceptionResponse(getMessageEn(key),getMessageAr(key));
    }
}
