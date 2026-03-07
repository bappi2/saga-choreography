package com.mmeftauddin.paymentservice.messaging;

import com.mmeftauddin.moviebookingcommons.events.BookingPaymentEvent;
import com.mmeftauddin.moviebookingcommons.events.SeatReservedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import static com.mmeftauddin.moviebookingcommons.common.KafkaConfigProperties.PAYMENT_EVENTS_TOPIC;
@Component
@Slf4j
public class PaymentEventsProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    public PaymentEventsProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void publishPaymentSuccessEvent(SeatReservedEvent event) {
        log.info("Publishing payment success event ...");
        BookingPaymentEvent paymentEvent=new BookingPaymentEvent(event.bookingId(),true,event.amount());
        kafkaTemplate.send(PAYMENT_EVENTS_TOPIC, event.bookingId(), paymentEvent);
    }
    public void publishPaymentFailureEvent(SeatReservedEvent event) {
        log.info("Publishing payment failure event ...");
        BookingPaymentEvent paymentEvent=new BookingPaymentEvent(event.bookingId(),false,event.amount());

        kafkaTemplate.send(PAYMENT_EVENTS_TOPIC, event.bookingId(), paymentEvent);
    }
}
