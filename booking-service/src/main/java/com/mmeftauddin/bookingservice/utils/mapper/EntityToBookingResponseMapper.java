package com.mmeftauddin.bookingservice.utils.mapper;

import com.mmeftauddin.bookingservice.entity.Booking;
import com.mmeftauddin.moviebookingcommons.response.BookingResponse;

public class EntityToBookingResponseMapper {
    public static BookingResponse map(Booking booking) {
        return new BookingResponse(booking.getBookingCode(),
                booking.getStatus());
    }
}
