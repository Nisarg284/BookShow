package com.n23.bookshow.cinema.service;


import com.n23.bookshow.cinema.dto.CreateSeatRequest;
import com.n23.bookshow.cinema.dto.SeatResponse;
import com.n23.bookshow.cinema.entity.Screen;
import com.n23.bookshow.cinema.entity.Seat;
import com.n23.bookshow.cinema.repository.ScreenRepository;
import com.n23.bookshow.cinema.repository.SeatRepository;
import com.n23.bookshow.common.exception.ScreenAlreadyExistsException;
import com.n23.bookshow.common.exception.ScreenNotFoundException;
import com.n23.bookshow.common.exception.SeatAlreadyExistsException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class SeatService {

    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;

    public SeatService(ScreenRepository screenRepository, SeatRepository seatRepository) {
        this.screenRepository = screenRepository;
        this.seatRepository = seatRepository;
    }


    @Transactional
    public SeatResponse createSeat(
            Long cinemaId,
            Long screenId,
            CreateSeatRequest request
    ){
        Screen screen = screenRepository.findByIdAndCinema_Id(screenId,cinemaId)
                .orElseThrow(() -> new ScreenNotFoundException(screenId));

        String rowLabel = request.rowLabel()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (seatRepository.existsByScreen_IdAndRowLabelIgnoreCaseAndSeatNumber(
                screenId,rowLabel, request.seatNumber()
        )){
            throw new SeatAlreadyExistsException(
                    rowLabel,
                    request.seatNumber()
            );

        }

        Seat seat = new Seat(
                rowLabel,
                request.seatNumber(),
                request.seatType());

        screen.addSeat(seat);

        Seat saved = seatRepository.save(seat);

        return mapToResponse(saved,screen);
    }

    public List<SeatResponse> getSeats(
            Long cinemaId,
            Long screenId
    ){
        Screen screen = screenRepository.findByIdAndCinema_Id(screenId, cinemaId)
                .orElseThrow(() -> new ScreenNotFoundException(screenId));

        return seatRepository
                .findAllByScreen_IdOrderByRowLabelAscSeatNumberAsc(screenId)
                .stream()
                .map(seat -> mapToResponse(seat,screen))
                .toList();
    }

    private SeatResponse mapToResponse(Seat seat, Screen screen) {
        return new SeatResponse(
                seat.getId(),
                seat.getRowLabel(),
                seat.getSeatNumber(),
                seat.getSeatType(),
                seat.isActive(),
                screen.getId(),
                screen.getName()

        );
    }
}
