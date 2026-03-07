package com.mmeftauddin.seatinventoryservice.service;

import com.mmeftauddin.moviebookingcommons.events.BookingCreatedEvent;
import com.mmeftauddin.moviebookingcommons.events.SeatReservedEvent;
import com.mmeftauddin.seatinventoryservice.entity.SeatInventory;
import com.mmeftauddin.seatinventoryservice.messaging.SeatReserveProducer;
import com.mmeftauddin.seatinventoryservice.repository.SeatInventoryRepository;
import com.mmeftauddin.seatinventoryservice.utils.SeatStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class SeatInventoryService {
    private final SeatInventoryRepository seatInventoryRepository;
    private final SeatReserveProducer seatReserveProducer;

    public SeatInventoryService(SeatInventoryRepository  seatInventoryRepository,  SeatReserveProducer seatReserveProducer) {
        this.seatInventoryRepository = seatInventoryRepository;
        this.seatReserveProducer = seatReserveProducer;
    }
    // Add service methods to manage seat inventory
    public void handleBooking(BookingCreatedEvent event) {
        log.info("SeatInventoryService:: Processing bookingCreated for bookingId {}", event.bookingId());
        List<SeatInventory> seats = seatInventoryRepository.findByShowIdAndSeatNumberIn(event.showId(), event.seatIds());
        // check all seats are available
        boolean allAvailable = seats.stream()
                .allMatch(s -> s.getStatus() == SeatStatus.AVAILABLE);
        if (allAvailable) {
            seats.forEach( seatInventory -> {
                seatInventory.setStatus(SeatStatus.LOCKED);
                seatInventory.setCurrentBookingId(event.bookingId());
            });
            seatInventoryRepository.saveAll(seats);
            seatReserveProducer
                    .publishSeatReserveEvents(new SeatReservedEvent(event.bookingId(), true, event.amount()));
            log.info("SeatInventoryService:: Seats locked successfully for bookingId {}", event.bookingId());
        }
        else
        {
            log.warn("SeatInventoryService:: Seat locking failed for bookingId {}. Some seats are not available.", event.bookingId());
            // Publish seat reserved event with failure
            seatReserveProducer
                    .publishSeatReserveEvents(new SeatReservedEvent(event.bookingId(), false, event.amount()));
        }
    }
    public void releaseSeatsOnPaymentFailure(String bookingId) {
        log.info("SeatInventoryService:: Releasing seats for bookingId {}", bookingId);
        List<SeatInventory> bookingSeats = seatInventoryRepository.findByCurrentBookingId(bookingId);

        bookingSeats.forEach(s -> {
            s.setStatus(SeatStatus.AVAILABLE);
            s.setCurrentBookingId(null);
        });

        seatInventoryRepository.saveAll(bookingSeats);
        log.info("SeatInventoryService:: Seats released successfully for bookingId {}", bookingId);

        //send failed event to downstream (booking-service)

        seatReserveProducer
                .publishSeatReserveEvents(new SeatReservedEvent(bookingId, false, 0));
    }
}
