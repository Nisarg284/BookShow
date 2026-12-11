package com.n23.bookshow.showtime.controller;


import com.n23.bookshow.showtime.dto.CreateShowRequest;
import com.n23.bookshow.showtime.dto.ShowResponse;
import com.n23.bookshow.showtime.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cinema/{cinemaId}/screens/{screenId}/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @PostMapping
    public ResponseEntity<ShowResponse>createShow(
            @PathVariable Long cinemaId,
            @PathVariable Long screenId,
            @Valid @RequestBody CreateShowRequest request
            ){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(showService.createShow(cinemaId, screenId, request));
    }

    @GetMapping
    public ResponseEntity<List<ShowResponse>> getShows(
            @PathVariable Long cinemaId,
            @PathVariable Long screenId
    ){
        return ResponseEntity
                .ok(showService.getShowsByScreen(cinemaId, screenId));
    }
}
