package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "flights")
@Data
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long flight_id;

    @Column(nullable = false, length = 80)
    private String airline;

    @Column(nullable = false, length = 3)
    private String origin;

    @Column(nullable = false, length = 3)
    private String destination;

    @Column(nullable = false)
    private LocalDateTime departure_time;

    @Column(nullable = false)
    private LocalDateTime arrival_time;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal base_price;

    @Column(nullable = false)
    private int seats_total;

    @Column(nullable = false)
    private int seats_available;

	public Object map(Object object) {
		// TODO Auto-generated method stub
		return null;
	}
}