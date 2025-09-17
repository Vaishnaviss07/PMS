package com.jspiders.pms.dto;

import lombok.Data;

@Data
public class AddUserResponse {

    private  String message;
    private boolean success;
    private String name;

}
