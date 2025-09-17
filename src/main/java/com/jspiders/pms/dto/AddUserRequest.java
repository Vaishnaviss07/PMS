package com.jspiders.pms.dto;

import lombok.Data;

@Data
public class AddUserRequest {

    private String name;
    private String email;
    private String role;
}

