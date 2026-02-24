package com.example.demo.parking.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class LotResponseDTO
{
    private Long id;
    private String name;
    private String location;
    private int totalSlots;
    private LocalDateTime createdAt;
}
