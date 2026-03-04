package com.mmeftauddin.moviebookingcommons.events;

public record SeatReservedEvent(String bookingId, boolean reserved, long amount) {
}
