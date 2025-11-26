package com.example.demo.dto;

import lombok.Data;

@Data
public class BookingRequest {
    private Long userId;
    private Long flightId;
    private String seatClass; // "ECONOMY", "BUSINESS", "FIRST"
}