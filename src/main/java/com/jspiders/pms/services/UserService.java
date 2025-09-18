package com.jspiders.pms.services;

import com.jspiders.pms.dto.AddUserRequest;
import com.jspiders.pms.errors.DuplicateUserException;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public  String createUser(AddUserRequest addUserRequest){
        System.out.println("this is creatrUser of UserService");

        //logic to add user
        //assume user already exist

        DuplicateUserException duplicateUserException =
                new DuplicateUserException("User already exist :"+addUserRequest.getEmail());

        throw DuplicateUserException ;

    }

}
