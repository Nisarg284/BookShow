package com.n23.bookshow.booking.service;


import com.n23.bookshow.booking.dto.BookingResponse;
import com.n23.bookshow.booking.dto.BookingSeatResponse;
import com.n23.bookshow.booking.dto.CreateBookingRequest;
import com.n23.bookshow.booking.entity.Booking;
import com.n23.bookshow.booking.entity.BookingSeat;
import com.n23.bookshow.booking.repository.BookingRepository;
import com.n23.bookshow.booking.repository.BookingSeatRepository;
import com.n23.bookshow.common.exception.*;
import com.n23.bookshow.showtime.entity.MovieShow;
import com.n23.bookshow.showtime.entity.ShowSeat;
import com.n23.bookshow.showtime.entity.ShowSeatStatus;
import com.n23.bookshow.showtime.entity.ShowStatus;
import com.n23.bookshow.showtime.repository.ShowRepository;
import com.n23.bookshow.showtime.repository.ShowSeatRepository;
import com.n23.bookshow.user.entity.User;
import com.n23.bookshow.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BookingService {

    private static final int HOLD_DURATION_MINUTES = 5;
    private static final ZoneId BUSINESS_ZONE = ZoneId.of("Asia/Kolkata");
    private final UserRepository userRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;

    public BookingService(UserRepository userRepository, ShowRepository showRepository, ShowSeatRepository showSeatRepository, BookingRepository bookingRepository, BookingSeatRepository bookingSeatRepository) {
        this.userRepository = userRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
    }


    public BookingResponse holdSeats(
            Long showId,
            CreateBookingRequest request
    ){

        // 1. Validate duplicate seat IDs
        List<Long> requestIds = request.showSeatIds();
        Set<Long> uniqueIds = new HashSet<>(requestIds);

        if(uniqueIds.size() != requestIds.size()){
            throw new InvalidSeatSelectionException(
                    "Duplicate seat IDs are not allowed"
            );
        }

        // 2. Find Active customer
        User user = userRepository
                .findByIdAndActiveTrue(request.userId())
                .orElseThrow(() -> new UserNotFoundException(request.userId()));

        // 3 Find requested Show
        MovieShow show = showRepository
                .findById(showId)
                .orElseThrow(() -> new ShowNotFoundException(showId));

        LocalDateTime now = LocalDateTime.now(BUSINESS_ZONE);

        // 4. Validate show status and time
        if (show.getStatus() != ShowStatus.SCHEDULED){
            throw new ShowNotBookableException(
                    "This show is not available for Booking"
            );
        }

        if (!show.getStartTime().isAfter(now)){
            throw new ShowNotBookableException(
                    "Tickets cannot be booked for a show that has already started"
            );
        }

        // 5. Lock requested ShowSeat records
        List<ShowSeat> selectedSeats =
                showSeatRepository.findAllForUpdateByShowIdAndIds(
                        showId,
                        requestIds
                                .stream()
                                .sorted()
                                .toList()
                );

        // 6. Verify all selected seats belong to this show
        if(selectedSeats.size() != requestIds.size()){
            throw new InvalidSeatSelectionException(
                    "One or more selected seats do not belong to this show."
            );
        }

        // 7. Validate seat availability
        for (ShowSeat seat : selectedSeats){
            if (seat.getStatus() != ShowSeatStatus.AVAILABLE){
                throw new SeatUnavailableException(seat.getId());
            }
        }


        // 8. Calculate total booking amount
        BigDecimal totalAmount = selectedSeats.stream()
                .map(ShowSeat::getPrice)
                .reduce(BigDecimal.ZERO,BigDecimal::add);


        // 9. Calculate hold expiration
        LocalDateTime expiresAt = now.plusMinutes(HOLD_DURATION_MINUTES);


        // 10. Create booking
        Booking booking = new Booking(
                user,
                show,
                totalAmount,
                expiresAt,
                now
        );


        Booking savedBooking = bookingRepository.save(booking);

        // 11. Create BookingSeat records
        List<BookingSeat> bookingSeats = selectedSeats.stream()
                .map(showSeat -> new BookingSeat(
                        savedBooking,
                        showSeat,
                        showSeat.getPrice()
                )).toList();

        bookingSeatRepository.saveAll(bookingSeats);

        selectedSeats.forEach(
                seat -> seat.holdUntil(expiresAt)
        );

        return mapToResponse(
                savedBooking,
                selectedSeats
        );


    }

    private BookingResponse mapToResponse(Booking savedBooking, List<ShowSeat> selectedSeats) {

        List<BookingSeatResponse> seats = selectedSeats.stream()
                .map(seat -> new BookingSeatResponse(
                        seat.getId(),
                        seat.getSeat().getRowLabel(),
                        seat.getSeat().getSeatNumber(),
                        seat.getPrice()
                )).toList();

        return new BookingResponse(
                savedBooking.getId(),
                savedBooking.getBookingReference(),
                savedBooking.getShow().getId(),
                savedBooking.getStatus(),
                savedBooking.getTotalAmount(),
                savedBooking.getExpiresAt(),
                seats
        );
    }
}
