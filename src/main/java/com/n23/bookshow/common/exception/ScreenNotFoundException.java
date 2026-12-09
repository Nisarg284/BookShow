package com.n23.bookshow.common.exception;

public class ScreenNotFoundException extends RuntimeException {
    public ScreenNotFoundException(Long screenId) {
        super("Screen not found with ID: "+screenId);
    }
}
