package com.n23.bookshow.movie.service;


import com.n23.bookshow.common.exception.MovieNotFoundException;
import com.n23.bookshow.movie.dto.request.CreateMovieRequest;
import com.n23.bookshow.movie.dto.request.UpdateMovieRequest;
import com.n23.bookshow.movie.dto.response.MovieResponse;
import com.n23.bookshow.movie.entity.Movie;
import com.n23.bookshow.movie.repository.MovieRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovieService {


    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }


    @Transactional
    public MovieResponse createMovie(CreateMovieRequest request){

        Movie movie = Movie.builder()
                .title(request.title())
                .description(request.description())
                .durationMinutes(request.durationMinutes())
                .language(request.language())
                .releaseDate(request.releaseDate())
                .build();

        Movie savedMovie = movieRepository.save(movie);

        return mapToResponse(savedMovie);
    }

    @Transactional(readOnly = true)
    public Page<MovieResponse> getAllMovies(Pageable pageable){
        return movieRepository.findByActiveTrue(pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public MovieResponse getMovieById(Long id){
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(id));

        return mapToResponse(movie);
    }

    @Transactional
    public MovieResponse updateMovie(
            Long id,
            UpdateMovieRequest request
    ){
        Movie movie = movieRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new MovieNotFoundException(id));

        movie.updateDetails(
                request.title(),
                request.description(),
                request.durationMinutes(),
                request.language(),
                request.releaseDate()
                );

        return mapToResponse(movie);
    }

    public void deactivateMovie(Long id){

        Movie movie = movieRepository
                .findByIdAndActiveTrue(id)
                .orElseThrow(() -> new MovieNotFoundException(id));

        movie.deactivate();
    }


    private MovieResponse mapToResponse(Movie savedMovie) {

        return new MovieResponse(
                savedMovie.getId(),
                savedMovie.getTitle(),
                savedMovie.getDescription(),
                savedMovie.getDurationMinutes(),
                savedMovie.getLanguage(),
                savedMovie.getReleaseDate(),
                savedMovie.isActive()
        );
    }
}
