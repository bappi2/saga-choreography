package com.mmeftauddin.seatinventoryservice.entity;

import com.mmeftauddin.seatinventoryservice.utils.SeatStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "seat_inventory")
public class SeatInventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String theaterId;
    private String showId;
    private String seatNumber;
    private String screenId;
    @Enumerated(EnumType.STRING)
    private SeatStatus status;
    private String currentBookingId; // if seat is locked/reserved for booking
    private LocalDateTime lastUpdated;

    @PrePersist
    @PreUpdate
    public void onUpdate() {
        lastUpdated = LocalDateTime.now();
    }
}
