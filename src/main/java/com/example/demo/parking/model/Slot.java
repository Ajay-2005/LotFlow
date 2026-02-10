package com.example.demo.parking.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.demo.booking.model.Booking;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "slots", uniqueConstraints = @UniqueConstraint(columnNames = {"lot_id", "slot_number"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Slot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "lot_id", nullable = false)
    private ParkingLot lot;

    @Column(nullable = false)
    private Integer slotNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SlotStatus status;

    @Builder.Default
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "slot")
    private List<Booking> bookings;

    public enum SlotStatus {
        FREE, RESERVED, OCCUPIED
    }
}

