package com.example.demo.policy.models;

import com.example.demo.booking.model.Booking;
import com.example.demo.violation.model.Violation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "policies")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String policyName;

    @Column(nullable = false)
    private Integer gracePeriod;

    @Column(nullable = false)
    private Integer extraChargePerHour;

    @Column(nullable = false)
    private Integer maxOverstay;

    @Builder.Default
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "policy")
    private List<Booking> bookings;

    @OneToMany(mappedBy = "policy")
    private List<Violation> violations;
}

