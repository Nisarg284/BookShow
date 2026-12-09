package com.n23.bookshow.common.exception;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<ApiError> handleMovieNotFound(
            MovieNotFoundException ex,
            HttpServletRequest request
    ){
        ApiError error = new ApiError(
                Instant.now(),
                404,
                "Not Found",
                ex.getMessage(),
                request.getRequestURI()
        );


        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(error);
    }


    @ExceptionHandler(CinemaNotFoundException.class)
    public ResponseEntity<ApiError> handleCinemaNotFound(
            CinemaNotFoundException ex,
            HttpServletRequest req
    ){
        ApiError error = new ApiError(
                Instant.now(),
                404,
                "Not Found",
                ex.getMessage(),
                req.getRequestURI()
        );


        return ResponseEntity.status(
                HttpStatus.NOT_FOUND
        ).body(error);
    }


    @ExceptionHandler(ScreenAlreadyExistsException.class)
    public ResponseEntity<ApiError> handleDuplicateScreen(
            ScreenAlreadyExistsException ex,
            HttpServletRequest req
    ){
        ApiError error = new ApiError(
                Instant.now(),
                409,
                "Conflict",
                ex.getMessage(),
                req.getRequestURI()
        );


        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }


}
