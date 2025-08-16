package com.zomato.zomatoDemo.controller;


import com.zomato.zomatoDemo.controller.Response.ApiResponse;
import com.zomato.zomatoDemo.domain.User;
import com.zomato.zomatoDemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/user")
public class UserController {


    @Autowired
    public UserService userService;

    private ApiResponse apiResponse;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> saveUser(@RequestBody User user) {
        apiResponse = new ApiResponse(HttpStatus.OK.value(), HttpStatus.OK.getReasonPhrase(), userService.saveUser(user));
        return ResponseEntity.ok(apiResponse);
    }
}
