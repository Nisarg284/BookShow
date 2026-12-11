package com.n23.bookshow.cinema.repository;

import com.n23.bookshow.cinema.entity.Screen;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT s from Screen s
            where s.id = :screenId
            AND s.cinema.id = :cinemaId

""")
    Optional<Screen> findForScheduling(
            @Param("cinemaId") Long cinemaId,
            @Param("screenId") Long screenId
    );
}