package com.example.fund_management_application.util;


import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
public class ApiResponse {

    private String message;
    private Object data;
}
