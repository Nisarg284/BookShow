package com.n23.bookshow.common.exception;

public class ShowNotBookableException extends RuntimeException {
    public ShowNotBookableException(String message) {
        super(message);
    }
}
