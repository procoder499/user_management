package com.steven.backend.user_management.exception;

public class UserNotFoundException extends AppException{
    public UserNotFoundException(Long id){
        super("USER_NOT_FOUND", "User not found with id = " + id);
    }
}
