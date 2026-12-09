package com.n23.bookshow.common.exception;

public class ScreenAlreadyExistsException extends RuntimeException {
    public ScreenAlreadyExistsException(String name) {
        super("Screen already exists with name: "+name);
    }
}