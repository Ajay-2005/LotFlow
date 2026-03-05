package com.example.demo.policy.dto;


import com.example.demo.parking.model.Slot.SlotCategory;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PricingPolicyRequestDTO {
    
    @NotNull
    private SlotCategory slotCategory;

    @NotNull
    @Min(0)
    private Integer pricePerHour;

    private LocalTime startTime;
    private LocalTime endTime;

    private Boolean isActive;
}