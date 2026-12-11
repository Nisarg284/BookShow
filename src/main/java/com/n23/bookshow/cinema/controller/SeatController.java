package com.n23.bookshow.cinema.controller;


import com.n23.bookshow.cinema.dto.CreateSeatRequest;
import com.n23.bookshow.cinema.dto.SeatResponse;
import com.n23.bookshow.cinema.repository.SeatRepository;
import com.n23.bookshow.cinema.service.SeatService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cinemas/{cinemaId}/screens/{screenId}/seats")
public class SeatController {


    private final SeatService seatService;


    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }


    @PostMapping
    public ResponseEntity<SeatResponse> createSeat(
            @PathVariable Long cinemaId,
            @PathVariable Long screenId,
            @RequestBody CreateSeatRequest request
            ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(seatService.createSeat(cinemaId, screenId, request));
    }


    @GetMapping
    public ResponseEntity<List<SeatResponse>> getSeats(
            @PathVariable Long cinemaId,
            @PathVariable Long screenId
    ){
        return  ResponseEntity.ok(
                seatService.getSeats(cinemaId, screenId)
        );
    }
}
