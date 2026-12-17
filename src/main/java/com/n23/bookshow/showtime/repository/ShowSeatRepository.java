package com.n23.bookshow.showtime.repository;

import com.n23.bookshow.showtime.entity.ShowSeat;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {


    @Query("""
            select ss
            from ShowSeat ss
            join fetch ss.seat
            where ss.show.id = :show_id
            order by ss.seat.rowLabel ASC,
            ss.seat.seatNumber ASC
            """)
    List<ShowSeat> findAllByShowIdWithSeat(
            @Param("show_id") Long showId
    );

    long countByShow_Id(Long showId);



    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            select ss
            from ShowSeat ss
            where ss.show.id = :showId
            and ss.id in  :showSeatIds
            order by ss.id
            """)
    List<ShowSeat> findAllForUpdateByShowIdAndIds(
            @Param("showId") Long showId,
            @Param("showSeatIds")Collection<Long>showSeatIds
            );
}