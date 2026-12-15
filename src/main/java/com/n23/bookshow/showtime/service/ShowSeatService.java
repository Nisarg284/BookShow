package com.n23.bookshow.showtime.service;


import com.n23.bookshow.common.exception.ShowNotFoundException;
import com.n23.bookshow.showtime.entity.ShowSeat;
import com.n23.bookshow.showtime.entity.ShowSeatResponse;
import com.n23.bookshow.showtime.repository.ShowRepository;
import com.n23.bookshow.showtime.repository.ShowSeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowSeatService {


    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;

    public ShowSeatService(ShowRepository showRepository, ShowSeatRepository showSeatRepository) {
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
    }

    public List<ShowSeatResponse> getSeatsByShow(Long showId){
        if (!showRepository.existsById(showId)){
            throw new ShowNotFoundException(showId);
        }

        return showSeatRepository
                .findAllByShowIdWithSeat(showId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ShowSeatResponse mapToResponse(ShowSeat showSeat) {

        return new ShowSeatResponse(
                showSeat.getId(),
                showSeat.getSeat().getId(),
                showSeat.getSeat().getRowLabel(),
                showSeat.getSeat().getSeatNumber(),
                showSeat.getSeat().getSeatType(),
                showSeat.getPrice(),
                showSeat.getStatus()
        );
    }
}
