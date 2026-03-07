package com.mmeftauddin.seatinventoryservice.listener;

import com.mmeftauddin.moviebookingcommons.events.BookingPaymentEvent;
import com.mmeftauddin.seatinventoryservice.service.SeatInventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import static com.mmeftauddin.moviebookingcommons.common.KafkaConfigProperties.PAYMENT_EVENTS_TOPIC;
import static com.mmeftauddin.moviebookingcommons.common.KafkaConfigProperties.SEAT_EVENT_GROUP;

@Component
@Slf4j
public class PaymentStatusListener {
    private final SeatInventoryService seatInventoryService;
    public PaymentStatusListener(final SeatInventoryService seatInventoryService) {
        this.seatInventoryService = seatInventoryService;
    }
    @KafkaListener(topics = PAYMENT_EVENTS_TOPIC, groupId = SEAT_EVENT_GROUP)
    public void consumePaymentStatusEvents(BookingPaymentEvent event) {
        log.info("PaymentStatusListener:: Consuming Booking payment status event {}", event.bookingId());


        if(event.paymentCompleted()){
            log.info("Payment status succeeded for bookingId: {}", event.bookingId());
        }else{
            log.info("Payment failed for bookingId: {}, releasing seats.", event.bookingId());
            seatInventoryService.releaseSeatsOnPaymentFailure(event.bookingId());
        }

    }
}
