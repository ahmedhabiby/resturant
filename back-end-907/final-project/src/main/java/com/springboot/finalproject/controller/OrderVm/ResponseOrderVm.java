package com.springboot.finalproject.controller.OrderVm;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseOrderVm {
    private String code;
    private double totalPrice;
    private double totalNumber;

    public ResponseOrderVm(String code, Double totalPrice, double totalElements) {
        this.code = code;
        this.totalPrice = totalPrice;
        this.totalNumber = totalElements;
    }
}
