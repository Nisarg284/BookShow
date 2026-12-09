package com.n23.bookshow.common.exception;

public class CinemaNotFoundException extends RuntimeException {
    public CinemaNotFoundException(Long id) {
        super("Cinema Not found with id: "+id);
    }
}
