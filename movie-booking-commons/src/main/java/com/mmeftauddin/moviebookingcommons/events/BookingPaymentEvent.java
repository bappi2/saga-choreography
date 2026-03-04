package com.mmeftauddin.moviebookingcommons.events;

public record BookingPaymentEvent(String bookingId, boolean paymentCompleted, long amount) {
}
