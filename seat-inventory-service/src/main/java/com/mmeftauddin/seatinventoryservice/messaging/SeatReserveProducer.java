package com.mmeftauddin.seatinventoryservice.messaging;

import com.mmeftauddin.moviebookingcommons.events.SeatReservedEvent;
import com.mmeftauddin.seatinventoryservice.repository.SeatInventoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import static com.mmeftauddin.moviebookingcommons.common.KafkaConfigProperties.SEAT_RESERVED_TOPIC;

@Component
@Slf4j
public class SeatReserveProducer {
    private final KafkaTemplate<String, SeatReservedEvent> kafkaTemplate;
    private SeatReserveProducer(KafkaTemplate<String, SeatReservedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void publishSeatReserveEvents(SeatReservedEvent  reservedEvent) {
        try {
            log.info("SeatReserveProducer:: Publishing seatReserved event for bookingId {}", reservedEvent.bookingId());
            kafkaTemplate.send(SEAT_RESERVED_TOPIC, reservedEvent.bookingId(), reservedEvent);
        }
        catch (Exception e) {
            log.error("SeatReserveProducer:: Error publishing seatReserved event bookingId {} : {}", reservedEvent.bookingId(), e );
        }
    }
}
