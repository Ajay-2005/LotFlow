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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


@RestController
@RequestMapping("/api/parking/lots")
@RequiredArgsConstructor
public class ParkingLotController {
    private final ParkingLotService parkingLotService;
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LotResponseDTO> createLot(
            @Valid @RequestBody LotCreationDTO  request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Roles: " + authentication.getAuthorities());
        LotResponseDTO response = parkingLotService.createLot(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping
    public ResponseEntity<?> getAllLots() {
        return ResponseEntity.ok(parkingLotService.getAllLots());
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getLotById(@PathVariable Long id) {
        return ResponseEntity.ok(parkingLotService.getLotById(id));
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getLotByName(@PathVariable String name) {
        return ResponseEntity.ok(parkingLotService.getLotByName(name));
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteLot(@PathVariable Long id) {
        parkingLotService.deleteLot(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LotResponseDTO> updateLot(
            @PathVariable Long id,
            @Valid @RequestBody LotCreationDTO request) {
        LotResponseDTO response = parkingLotService.updateLot(id, request);
        return ResponseEntity.ok(response);
    }
}


