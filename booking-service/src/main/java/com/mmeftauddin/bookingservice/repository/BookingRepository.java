package com.mmeftauddin.bookingservice.repository;

import com.mmeftauddin.bookingservice.entity.Booking;
import org.springframework.data.repository.CrudRepository;

public interface BookingRepository extends CrudRepository<Booking, Long> {
    Booking findByBookingCode(String bookingId);
}
