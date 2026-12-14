package com.n23.bookshow.showtime.service;


import com.n23.bookshow.cinema.entity.Screen;
import com.n23.bookshow.cinema.entity.Seat;
import com.n23.bookshow.cinema.entity.SeatType;
import com.n23.bookshow.cinema.repository.ScreenRepository;
import com.n23.bookshow.cinema.repository.SeatRepository;
import com.n23.bookshow.common.exception.InvalidShowScheduleException;
import com.n23.bookshow.common.exception.MovieNotFoundException;
import com.n23.bookshow.common.exception.ScreenNotFoundException;
import com.n23.bookshow.common.exception.ShowScheduleConflictException;
import com.n23.bookshow.movie.entity.Movie;
import com.n23.bookshow.movie.repository.MovieRepository;
import com.n23.bookshow.showtime.dto.CreateShowRequest;
import com.n23.bookshow.showtime.dto.ShowResponse;
import com.n23.bookshow.showtime.entity.MovieShow;
import com.n23.bookshow.showtime.entity.ShowSeat;
import com.n23.bookshow.showtime.entity.ShowStatus;
import com.n23.bookshow.showtime.repository.ShowRepository;
import com.n23.bookshow.showtime.repository.ShowSeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
public class ShowService {


    private static final int PREPARATION_BUFFER_MINUTES = 15;

    private static final ZoneId BUSINESS_ZONE = ZoneId.of("Asia/Kolkata");
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final ShowSeatRepository showSeatRepository;

    public ShowService(MovieRepository movieRepository, ScreenRepository screenRepository, ShowRepository showRepository, SeatRepository seatRepository, ShowSeatRepository showSeatRepository) {
        this.movieRepository = movieRepository;
        this.screenRepository = screenRepository;
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
        this.showSeatRepository = showSeatRepository;
    }


    @Transactional
    public ShowResponse createShow(
            Long cinemaId,
            Long screenId,
            CreateShowRequest request
    ){
        // Validate requested start time
        LocalDateTime startTime = request.startTime();

        if(!startTime.isAfter(LocalDateTime.now(BUSINESS_ZONE))){
            throw new InvalidShowScheduleException(
                    "Show start time must be in the future."
            );
        }

        // Find active movie
        Movie movie = movieRepository
                .findByIdAndActiveTrue(request.movieId())
                .orElseThrow(
                        () -> new MovieNotFoundException(request.movieId())
                );

        // Lock the screen row
        Screen screen = screenRepository
                .findForScheduling(cinemaId, screenId)
                .orElseThrow(
                        () -> new ScreenNotFoundException(screenId)
                );

        List<Seat> physicalSeats = seatRepository
                .findAllByScreen_IdAndActiveTrueOrderByRowLabelAscSeatNumberAsc(screenId);

        if (physicalSeats.isEmpty()){
            throw new InvalidShowScheduleException("Cannot schedule a show because this screen has no active seats.");
        }


        LocalDateTime endTime =
                startTime.plusMinutes(movie.getDurationMinutes());

        LocalDateTime screenAvailableAt =
                endTime.plusMinutes(PREPARATION_BUFFER_MINUTES);

        long conflict = showRepository
                .countByScreen_IdAndStatusAndStartTimeLessThanAndScreenAvailableAtGreaterThan(
                        screenId,
                        ShowStatus.SCHEDULED,
                        screenAvailableAt,
                        startTime
                );

        if(conflict > 0){
            throw new ShowScheduleConflictException(screenId);
        }

        MovieShow movieShow = new MovieShow(
                movie,
                screen,
                startTime,
                endTime,
                screenAvailableAt,
                request.regularPrice(),
                request.premiumPrice(),
                request.reclinerPrice()
        );

        MovieShow savedShow = showRepository.save(movieShow);

        List<ShowSeat> showSeats = physicalSeats.stream()
                .map(seat -> new ShowSeat(
                        savedShow,
                        seat,
                        getPriceForSeat(seat.getSeatType(),request)
                ))
                .toList();

        showSeatRepository.saveAll(showSeats);
        return mapToResponse(savedShow);
    }

    private BigDecimal getPriceForSeat(SeatType seatType, CreateShowRequest request) {
        return switch (seatType){
            case REGULAR -> request.regularPrice();
            case PREMIUM -> request.premiumPrice();
            case RECLINER -> request.reclinerPrice();
        };
    }


    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByScreen(Long cinemaId,Long screenId){
        Screen screen = screenRepository.findByIdAndCinema_Id(screenId, cinemaId)
                .orElseThrow(() -> new ScreenNotFoundException(screenId));

        return showRepository
                .findAllByScreen_IdOrderByStartTimeAsc(screenId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ShowResponse mapToResponse(MovieShow savedShow) {

        return new ShowResponse(
                savedShow.getId(),
                savedShow.getMovie().getId(),
                savedShow.getMovie().getTitle(),
                savedShow.getScreen().getId(),
                savedShow.getScreen().getName(),
                savedShow.getStartTime(),
                savedShow.getEndTime(),
                savedShow.getScreenAvailableAt(),
                savedShow.getRegularPrice(),
                savedShow.getPremiumPrice(),
                savedShow.getReclinerPrice(),
                savedShow.getStatus()
        );
    }
}
