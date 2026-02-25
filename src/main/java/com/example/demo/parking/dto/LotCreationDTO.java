package com.example.demo.parking.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class LotCreationDTO {
    @NotBlank
    private String name;
    @NotBlank
    private String location;
    private int standardSlots;
    private int bikeSlots;
    private int evSlots;
}

