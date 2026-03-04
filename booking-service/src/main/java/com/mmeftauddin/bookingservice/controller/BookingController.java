package com.mmeftauddin.bookingservice.controller;

import com.mmeftauddin.bookingservice.service.BookingService;
import com.mmeftauddin.moviebookingcommons.request.BookingRequest;
import com.mmeftauddin.moviebookingcommons.response.BookingResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking-service")
public class BookingController {
    private final BookingService bookingService;
    public BookingController(final BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/bookSeat")
    public ResponseEntity<?> bookSeat(@RequestBody BookingRequest request) {
        BookingResponse response = bookingService.bookSeats(request);
        return ResponseEntity.ok(response);
    }

}
