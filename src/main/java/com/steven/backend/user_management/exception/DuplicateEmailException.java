package com.steven.backend.user_management.exception;

public class DuplicateEmailException extends AppException{
    public DuplicateEmailException(String email){
        super("DUPLICATE_EMAIL", "Email already exists: " + email);
    }
}
