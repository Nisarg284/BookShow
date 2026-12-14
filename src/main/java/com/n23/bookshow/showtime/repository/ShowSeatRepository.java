package com.n23.bookshow.showtime.repository;

import com.n23.bookshow.showtime.entity.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {


    @Query("""
            select ss
            from ShowSeat ss
            join fetch ss.seat
            where ss.movieShow.id = :showId
            order by ss.seat.rowLabel ASC,
            ss.seat.seatNumber ASC
            """)
    List<ShowSeat> findAllByShowIdWithSeat(
            @Param("show_id") Long showId
    );

    long countByShow_Id(Long showId);
}