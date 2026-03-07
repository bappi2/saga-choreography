package com.mmeftauddin.paymentservice.service;

import com.mmeftauddin.moviebookingcommons.events.BookingPaymentEvent;
import com.mmeftauddin.moviebookingcommons.events.SeatReservedEvent;
import com.mmeftauddin.paymentservice.exception.PaymentServiceException;
import com.mmeftauddin.paymentservice.messaging.PaymentEventsProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentService {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final PaymentEventsProducer paymentEventsProducer;

    public PaymentService(final PaymentEventsProducer paymentEventsProducer, final KafkaTemplate<String, Object> kafkaTemplate) {
        this.paymentEventsProducer = paymentEventsProducer;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void processPayment(SeatReservedEvent event) {
        try {
            log.info("Processing payment for bookingId: {}", event.bookingId());

            // Simulate payment failure scenario
            if (event.amount() > 2000) {
                log.info("Payment amount exceeds limit for bookingId: {}", event.bookingId());
                // failure events
                paymentEventsProducer.publishPaymentFailureEvent(event);
                //throw new RuntimeException("Payment amount exceeds limit");
            } else {
                // success event
                kafkaTemplate.send("payment-events",
                        new BookingPaymentEvent(event.bookingId(), true, event.amount()));
                paymentEventsProducer.publishPaymentSuccessEvent(event);
                log.info("✅ Payment successful for bookingId: {}", event.bookingId());

            }
        } catch (Exception e) {
            log.error("Payment failed for bookingId: {}. Reason: {}", event.bookingId(), e.getMessage());
            throw new PaymentServiceException("Payment processing failed for bookingId: " + event.bookingId());
        }
    }
}