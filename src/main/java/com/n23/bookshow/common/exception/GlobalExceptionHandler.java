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

    @ExceptionHandler(ScreenNotFoundException.class)
    public ResponseEntity<ApiError> handleScreenNotFound(
            ScreenNotFoundException ex,
            HttpServletRequest request
    ){
        ApiError error = new ApiError(
                Instant.now(),
                404,
                "Not Found",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(SeatAlreadyExistsException.class)
    public ResponseEntity<ApiError> handleSeatAlreadyExists(
            SeatAlreadyExistsException ex,
            HttpServletRequest request
    ){
        ApiError error = new ApiError(
                Instant.now(),
                409,
                "Conflict",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }


    @ExceptionHandler(ShowScheduleConflictException.class)
    public ResponseEntity<ApiError> handleShowConflict(
            ShowScheduleConflictException ex,
            HttpServletRequest request
    ){

        ApiError error = new ApiError(
                Instant.now(),
                409,
                "Conflict",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }


    public ResponseEntity<ApiError> handleInvalidSchedule(
            InvalidShowScheduleException ex,
            HttpServletRequest request
    ){
        ApiError error = new ApiError(
                Instant.now(),
                400,
                "Bad Request",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }


    @ExceptionHandler(ShowNotFoundException.class)
    public ResponseEntity<ApiError> handleShowNotFound(
            ShowNotFoundException exception,
            HttpServletRequest request
    ){
        ApiError error = new ApiError(
                Instant.now(),
                404,
                "Not Found",
                exception.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiError> handleUserNotFound(
            UserNotFoundException ex,
            HttpServletRequest request
    ){
        ApiError error = new ApiError(
                Instant.now(),
                404,
                "Not Found",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }


    @ExceptionHandler(InvalidSeatSelectionException.class)
    public ResponseEntity<ApiError> handleInvalidSeatSelection(
            InvalidSeatSelectionException ex,
            HttpServletRequest request
    ){
        ApiError error = new ApiError(
                Instant.now(),
                400,
                "Bad Request",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(SeatUnavailableException.class)
    public ResponseEntity<ApiError> handleSeatUnavailable(
            SeatUnavailableException ex,
            HttpServletRequest request
    ){
        ApiError error = new ApiError(
                Instant.now(),
                409,
                "Conflict",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(ShowNotBookableException.class)
    public ResponseEntity<ApiError> handleShowNotBookable(
            ShowNotBookableException ex,
            HttpServletRequest request
    ){
        ApiError error = new ApiError(
                Instant.now(),
                409,
                "Conflict",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }



}
