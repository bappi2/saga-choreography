package com.mmeftauddin.bookingservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static com.mmeftauddin.moviebookingcommons.common.KafkaConfigProperties.MOVIE_BOOKING_EVENTS_TOPIC;
@Configuration
public class KafkaConfig {
    //public static final String MOVIE_BOOKING_EVENTS_TOPIC = "movie-booking-events";
    @Bean
    public NewTopic createTransactionTopic() {
        return new NewTopic(MOVIE_BOOKING_EVENTS_TOPIC, 3, (short) 1);
    }

}
