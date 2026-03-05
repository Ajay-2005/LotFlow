package com.example.demo.policy.dto;

import java.time.LocalDateTime;
import java.time.LocalTime;
import lombok.*;
import com.example.demo.parking.model.Slot.SlotCategory;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PricingPolicyResponseDTO {
    private Long id;
    private SlotCategory slotCategory;
    private Integer pricePerHour;
    private LocalTime startTime;
    private LocalTime endTime;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
