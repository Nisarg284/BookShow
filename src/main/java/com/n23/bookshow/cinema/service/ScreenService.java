package com.n23.bookshow.cinema.service;


import com.n23.bookshow.cinema.dto.CreateScreenRequest;
import com.n23.bookshow.cinema.dto.ScreenResponse;
import com.n23.bookshow.cinema.entity.Cinema;
import com.n23.bookshow.cinema.entity.Screen;
import com.n23.bookshow.cinema.repository.CinemaRepository;
import com.n23.bookshow.cinema.repository.ScreenRepository;
import com.n23.bookshow.common.exception.CinemaNotFoundException;
import com.n23.bookshow.common.exception.ScreenAlreadyExistsException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final CinemaRepository cinemaRepository;

    public ScreenService(ScreenRepository screenRepository, CinemaRepository cinemaRepository) {
        this.screenRepository = screenRepository;
        this.cinemaRepository = cinemaRepository;
    }

    @Transactional
    public ScreenResponse addScreen(
            Long cinemaId,
            CreateScreenRequest request
    ){
        Cinema cinema = cinemaRepository.findById(cinemaId)
                .orElseThrow(() -> new CinemaNotFoundException(cinemaId));

        String screenName = request.name().trim();

        if (screenRepository.existsByCinema_IdAndNameIgnoreCase(
                cinemaId,screenName
        )){
            throw new ScreenAlreadyExistsException(screenName);
        }

        Screen screen = new Screen(screenName, cinema);

        Screen save = screenRepository.save(screen);

        return mapToResponse(save);
    }

    public List<ScreenResponse> getScreensByCinema(Long cinemaId){

        if(!cinemaRepository.existsById(cinemaId)){
            throw new CinemaNotFoundException(cinemaId);
        }
        return screenRepository
                .findAllByCinema_IdOrderByNameAsc(cinemaId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ScreenResponse mapToResponse(Screen save) {

        return new ScreenResponse(
                save.getId(),
                save.getName(),
                save.getCinema().getId(),
                save.getCinema().getName()
                );
    }
}
