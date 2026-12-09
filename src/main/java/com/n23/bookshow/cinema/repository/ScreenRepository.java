package com.n23.bookshow.cinema.repository;

import com.n23.bookshow.cinema.entity.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScreenRepository extends JpaRepository<Screen, Long> {

    boolean existsByCinema_IdAndNameIgnoreCase(
            Long cinemaId,String name
    );

    List<Screen> findAllByCinema_IdOrderByNameAsc(
            Long cinemaId
    );

    Optional<Screen>findByIdAndCinema_Id(Long screenId, Long cinemaId);
}