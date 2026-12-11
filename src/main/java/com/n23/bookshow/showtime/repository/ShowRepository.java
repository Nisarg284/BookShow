package com.n23.bookshow.showtime.repository;


import com.n23.bookshow.showtime.entity.MovieShow;
import com.n23.bookshow.showtime.entity.ShowStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<MovieShow,Long> {

    long countByScreen_IdAndStatusNotAndStartTimeLessThanAndScreenAvailableAtGreaterThan
            (
            Long screenId,
            ShowStatus status,
            LocalDateTime requestedScreenAvailableAt,
            LocalDateTime requestedStartTime
    );

    List<MovieShow> findAllByScreen_IdOrderByStartTimeAsc(Long screenId);

}
