package com.n23.bookshow.cinema.repository;


import com.n23.bookshow.cinema.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat,Long> {

    boolean existsByScreen_IdAndRowLabelIgnoreCaseAndSeatNumber(
            Long screenId,
            String rowLabel,
            Integer seatNumber
    );

    List<Seat> findAllByScreen_IdOrderByRowLabelAscSeatNumberAsc(
            Long screenId
    );

    List<Seat> findAllByScreen_IdAndActiveTrueOrderByRowLabelAscSeatNumberAsc(
            Long screenId
    );
}
