package com.n23.bookshow.showtime.controller;


import com.n23.bookshow.showtime.entity.ShowSeatResponse;
import com.n23.bookshow.showtime.service.ShowSeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/shows/{showId}/seats")
public class ShowSeatController {

    private final ShowSeatService showSeatService;

    public ShowSeatController(ShowSeatService showSeatService) {
        this.showSeatService = showSeatService;
    }

    @GetMapping
    public ResponseEntity<List<ShowSeatResponse>> getSeats(
            @PathVariable Long showId
    ){
        return ResponseEntity.ok(
                showSeatService.getSeatsByShow(showId)
        );
    }
}
