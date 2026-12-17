package com.n23.bookshow.common.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {
        super("User not found with ID: "+id);
    }
}
