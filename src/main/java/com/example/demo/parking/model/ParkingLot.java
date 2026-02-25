package com.example.demo.parking.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "parking_lot")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingLot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 255)
    private String location;

    // Slots by category
    @Column(nullable = false)
    private Integer standardSlots;

    @Column(nullable = false)
    private Integer bikeSlots;

    @Column(nullable = false)
    private Integer evSlots;

    // Optional convenience field
    public Integer getTotalSlots() {
        return (standardSlots != null ? standardSlots : 0) +
               (bikeSlots != null ? bikeSlots : 0) +
               (evSlots != null ? evSlots : 0);
    }

    @Builder.Default
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "lot")
    private List<Slot> slots;
}
