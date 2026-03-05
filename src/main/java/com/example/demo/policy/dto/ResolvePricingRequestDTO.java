package com.example.demo.policy.dto;

import com.example.demo.parking.model.Slot.SlotCategory;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResolvePricingRequestDTO {
    
    @NotNull(message = "Slot category is required")
    private SlotCategory slotCategory;
    
    @NotNull(message = "Current time is required")
    private LocalTime currentTime;
}
