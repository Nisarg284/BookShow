package com.n23.bookshow.cinema.controller;


import com.n23.bookshow.cinema.dto.CreateScreenRequest;
import com.n23.bookshow.cinema.dto.ScreenResponse;
import com.n23.bookshow.cinema.entity.Screen;
import com.n23.bookshow.cinema.service.ScreenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cinemas/{cinemaId}/screens")
public class ScreenController {

    private final ScreenService screenService;

    public ScreenController(ScreenService screenService) {
        this.screenService = screenService;
    }

    @PostMapping
    public ResponseEntity<ScreenResponse> addScreen(
            @PathVariable Long cinemaId,
            @Valid @RequestBody CreateScreenRequest request
            ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(screenService.addScreen(cinemaId, request));
    }

    @GetMapping
    public ResponseEntity<List<ScreenResponse>> getScreens(
            @PathVariable Long cinemaId
    ){
        return ResponseEntity.ok(screenService.getScreensByCinema(cinemaId));
    }
}
