package com.jspiders.pms.errors;

import lombok.Data;

@Data
public class ErrorResponse {
    private int Status;
    private  String Message;
}
