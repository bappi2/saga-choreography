package com.mmeftauddin.bookingservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Booking
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String bookingCode;
    private String showId;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> seatIds;
    private String userId;
    private String status;
    private Instant createdAt;
    private long amount;

}
