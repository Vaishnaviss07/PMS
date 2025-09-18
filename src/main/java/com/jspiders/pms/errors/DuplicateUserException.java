package com.jspiders.pms.errors;

public class DuplicateUserException extends RuntimeException {

    public DuplicateUserException(String errorMeggase){
        super(errorMeggase) ;
    }

}
