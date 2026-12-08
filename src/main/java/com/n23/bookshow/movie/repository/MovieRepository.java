package com.n23.bookshow.movie.repository;

import com.n23.bookshow.movie.entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MovieRepository
        extends JpaRepository<Movie,Long> {

    Page<Movie> findByActiveTrue(Pageable pageable);

    Optional<Movie> findByIdAndActiveTrue(Long id);
}
