package com.n23.bookshow.cinema.service;


import com.n23.bookshow.cinema.dto.CinemaResponse;
import com.n23.bookshow.cinema.dto.CreateCinemaRequest;
import com.n23.bookshow.cinema.entity.Cinema;
import com.n23.bookshow.cinema.repository.CinemaRepository;
import com.n23.bookshow.common.exception.CinemaNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CinemaService {


    private final CinemaRepository cinemaRepository;

    public CinemaService(CinemaRepository cinemaRepository) {
        this.cinemaRepository = cinemaRepository;
    }



    @Transactional
    public CinemaResponse createCinema(CreateCinemaRequest request){

        Cinema cinema = new Cinema(
                request.name(),
                request.address(),
                request.city(),
                request.state(),
                request.pincode()
        );

        Cinema savedCinema = cinemaRepository.save(cinema);

        return mapToResponse(savedCinema);
    }

    @Transactional(readOnly = true)
    public CinemaResponse getCinemaById(Long id){
        Cinema cinema = cinemaRepository.findById(id)
                .orElseThrow(() -> new CinemaNotFoundException(id));

        return mapToResponse(cinema);
    }


    private CinemaResponse mapToResponse(Cinema savedCinema) {

        return new CinemaResponse(
                savedCinema.getId(),
                savedCinema.getName(),
                savedCinema.getAddress(),
                savedCinema.getCity(),
                savedCinema.getState(),
                savedCinema.getPincode(),
                savedCinema.isActive()
        );
    }


}
