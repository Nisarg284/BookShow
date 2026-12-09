package com.n23.bookshow.cinema.controller;


import com.n23.bookshow.cinema.dto.CinemaResponse;
import com.n23.bookshow.cinema.dto.CreateCinemaRequest;
import com.n23.bookshow.cinema.service.CinemaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cinemas")
public class CinemaController {

    private final CinemaService cinemaService;

    public CinemaController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @PostMapping
    public ResponseEntity<CinemaResponse> createCinema(
            @Valid @RequestBody CreateCinemaRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cinemaService.createCinema(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CinemaResponse> getCinema(@PathVariable Long id){
        return ResponseEntity.ok(cinemaService.getCinemaById(id));
    }
}
