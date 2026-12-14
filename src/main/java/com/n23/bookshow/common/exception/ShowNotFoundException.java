package com.n23.bookshow.common.exception;

public class ShowNotFoundException extends RuntimeException {
    public ShowNotFoundException(Long showId) {
        super("Show not found with ID: "+showId);
    }
}
