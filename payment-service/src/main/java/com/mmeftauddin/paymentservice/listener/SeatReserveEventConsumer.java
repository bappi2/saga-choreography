package com.mmeftauddin.paymentservice.listener;

import com.mmeftauddin.moviebookingcommons.events.SeatReservedEvent;
import com.mmeftauddin.paymentservice.service.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import static com.mmeftauddin.moviebookingcommons.common.KafkaConfigProperties.PAYMENT_EVENT_GROUP;
import static com.mmeftauddin.moviebookingcommons.common.KafkaConfigProperties.SEAT_RESERVED_TOPIC;

@Component
@Slf4j
public class SeatReserveEventConsumer {
    private final PaymentService paymentService;
    public SeatReserveEventConsumer(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    @KafkaListener(topics = SEAT_RESERVED_TOPIC, groupId = PAYMENT_EVENT_GROUP)
    public void consume(SeatReservedEvent event) {
        try {
            log.info("Consumed SeatReservedEvent for bookingId: {} and event {}", event.bookingId(), event);
            if(event.reserved()) {
                paymentService.processPayment(event);
            }else{
                log.info("skipping payment processing as seat reservation failed for bookingId: {}", event.bookingId());
            }
        }
        catch (Exception e) {
            log.error("Error processing SeatReservedEvent for bookingId {}: {}", event.bookingId(), e.getMessage());
        }
    }

}
