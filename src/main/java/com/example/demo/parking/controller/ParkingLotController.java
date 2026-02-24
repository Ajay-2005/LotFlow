package com.example.demo.parking.controller;

import com.example.demo.parking.dto.LotCreationDTO;
import com.example.demo.parking.dto.LotResponseDTO;
import com.example.demo.parking.service.ParkingLotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/parking/lots")
@RequiredArgsConstructor
public class ParkingLotController {
    private final ParkingLotService parkingLotService;
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LotResponseDTO> createLot(
            @Valid @RequestBody LotCreationDTO  request) {
        LotResponseDTO response = parkingLotService.createLot(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}