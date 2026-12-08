package com.n23.bookshow.common.exception;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(Long id) {
        super("Movie not found with ID: "+id);
    }
}
