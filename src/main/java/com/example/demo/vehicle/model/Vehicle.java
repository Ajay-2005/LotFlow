package com.example.demo.vehicle.model;

import com.example.demo.auth.model.User;
import com.example.demo.booking.model.Booking;
import com.example.demo.parking.model.ParkingSession;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "vehicle", uniqueConstraints = @UniqueConstraint(columnNames = "vehicle_number"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @Column(nullable = false, length = 100)
    private String vehicleNumber;

    @Column(nullable = false, length = 50)
    private String vehicleType;

    @Builder.Default
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "vehicle")
    private List<Booking> bookings;

    @OneToMany(mappedBy = "vehicle")
    private List<ParkingSession> sessions;
}

