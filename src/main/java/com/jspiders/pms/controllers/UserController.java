package com.jspiders.pms.controllers;

import com.jspiders.pms.dto.AddUserRequest;
import com.jspiders.pms.dto.AddUserResponse;
import com.jspiders.pms.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Validated
public class UserController {
    private  final  UserController{
        @Autowired

    }

    @PostMapping
    public  ResponseEntity<String> AddUser(@RequestBody AddUserRequest addUserRequest){
        System.out.println("name :"+addUserRequest.getName());
        System.out.println("email :"+addUserRequest.getEmail());
        System.out.println("role :"+addUserRequest.getRole());
        return ResponseEntity.ok("user created..");
    }
    @PostMapping("/v2")
    public  ResponseEntity<AddUserResponse> addUSerV2(@RequestBody AddUserRequest addUserRequest){
        userService.createUser(addUserRequest);
    }


    @GetMapping("/{name}")
    public  ResponseEntity<String> getUser(@PathVariable String name){

        return  ResponseEntity.ok("hello "+name);
    }
    @GetMapping("/{name}/{email}")
    public  ResponseEntity<String> getUser(@PathVariable String name,@PathVariable String email){
        return  ResponseEntity.ok("hello "+name+" your email is :"+email);
    }
    @GetMapping
    public  ResponseEntity<String> getUserByEmailAndRole(@PathVariable String email,@PathVariable String role){
        return  ResponseEntity.ok("hello "+email+" your email is :"+email);
    }


}