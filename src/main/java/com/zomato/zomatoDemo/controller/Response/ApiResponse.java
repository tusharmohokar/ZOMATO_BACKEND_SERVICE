package com.zomato.zomatoDemo.controller.Response;


import lombok.AllArgsConstructor;
import lombok.Data;
@Data
@AllArgsConstructor
public class ApiResponse {

    private Integer statusCode;
    private String statusMessage;
    private Object data;
}
