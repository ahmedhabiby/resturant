package com.springboot.finalproject.exception;

import com.springboot.finalproject.Service.Impl.ResourceBundleException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

@ControllerAdvice
public class HandleException {
    private final ResourceBundleException resourceBundleException;

    @Autowired
    public HandleException(ResourceBundleException resourceBundleException) {
        this.resourceBundleException = resourceBundleException;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleException(Exception ex){
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(
               resourceBundleException.getMessage(ex.getMessage()));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ExceptionResponse>> handleValidationException(MethodArgumentNotValidException ex){
             List<ObjectError> errors= ex.getBindingResult().getAllErrors();
             return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(
                     errors.stream()
                             .map(error -> resourceBundleException.getMessage(error.getDefaultMessage()))
                             .toList());
    }
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ExceptionResponse> handleBadCredentialsException(BadCredentialsException ex){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(resourceBundleException.getMessage(ex.getMessage()));
    }
}
