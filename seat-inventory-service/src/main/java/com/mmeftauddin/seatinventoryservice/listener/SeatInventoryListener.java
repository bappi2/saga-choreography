package com.mmeftauddin.seatinventoryservice.listener;

import com.mmeftauddin.moviebookingcommons.events.BookingCreatedEvent;
import com.mmeftauddin.seatinventoryservice.SeatInventoryServiceApplication;
import com.mmeftauddin.seatinventoryservice.entity.SeatInventory;
import com.mmeftauddin.seatinventoryservice.service.SeatInventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import static com.mmeftauddin.moviebookingcommons.common.KafkaConfigProperties.MOVIE_BOOKING_EVENTS_TOPIC;
import static com.mmeftauddin.moviebookingcommons.common.KafkaConfigProperties.SEAT_EVENT_GROUP;

@Component
@Slf4j
public class SeatInventoryListener {
    private final SeatInventoryService seatInventoryService;

    public SeatInventoryListener(SeatInventoryService seatInventoryService) {
        this.seatInventoryService = seatInventoryService;
    }
    @KafkaListener(topics = MOVIE_BOOKING_EVENTS_TOPIC, groupId = SEAT_EVENT_GROUP)
    public void consumeBookingEvent(BookingCreatedEvent event) {
        log.info("SeatInventoryListener:: consume booking event for bookingId {}", event.bookingId());
        seatInventoryService.handleBooking(event);
    }
}
