package com.example.demo.parking.service;

import com.example.demo.parking.dto.LotResponseDTO;
import com.example.demo.parking.model.ParkingLot;
import com.example.demo.parking.model.Slot;
import com.example.demo.parking.repository.ParkingLotRepository;
import com.example.demo.parking.repository.ParkingSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.parking.dto.LotCreationDTO;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingLotService {
    private final ParkingLotRepository lotRepository;
    private final ParkingSlotRepository slotRepository;

    @Transactional
    public LotResponseDTO createLot(LotCreationDTO request) {
        if (lotRepository.existsByName(request.getName())) {
            throw new RuntimeException("Lot already exists");
        }
        ParkingLot lot = ParkingLot.builder()
                .name(request.getName())
                .location(request.getLocation())
                .standardSlots(request.getStandardSlots())
                .bikeSlots(request.getBikeSlots())
                .evSlots(request.getEvSlots())
                .build();
        ParkingLot savedLot = lotRepository.save(lot);
        List<Slot> slots = new ArrayList<>();
        // Standard slots
        for (int i = 0; i < request.getStandardSlots(); i++) {
            slots.add(
                    Slot.builder()
                            .lot(savedLot)
                            .slotNumber(i)
                            .category(Slot.SlotCategory.STANDARD)
                            .status(Slot.SlotStatus.FREE)
                            .build());
        }

        // Bike slots
        for (int i = 0; i < request.getBikeSlots(); i++) {
            slots.add(
                    Slot.builder()
                            .lot(savedLot)
                            .slotNumber(request.getStandardSlots() + i)
                            .category(Slot.SlotCategory.BIKE)
                            .status(Slot.SlotStatus.FREE)
                            .build());
        }

        // EV slots
        for (int i = 0; i < request.getEvSlots(); i++) {
            slots.add(
                    Slot.builder()
                            .lot(savedLot)
                            .slotNumber(request.getStandardSlots() + request.getBikeSlots() + i)
                            .category(Slot.SlotCategory.EV)
                            .status(Slot.SlotStatus.FREE)
                            .build());
        }

        slotRepository.saveAll(slots);
        return LotResponseDTO.builder()
                .id(savedLot.getId())
                .name(savedLot.getName())
                .location(savedLot.getLocation())
                .totalSlots(savedLot.getTotalSlots())
                .createdAt(savedLot.getCreatedAt())
                .build();
    }

    public List<LotResponseDTO> getAllLots() {
        List<ParkingLot> lots = lotRepository.findAll();
        List<LotResponseDTO> response = new ArrayList<>();
        for (ParkingLot lot : lots) {
            response.add(LotResponseDTO.builder()
                    .id(lot.getId())
                    .name(lot.getName())
                    .location(lot.getLocation())
                    .totalSlots(lot.getTotalSlots())
                    .createdAt(lot.getCreatedAt())
                    .build());
        }
        return response;
    }

    public LotResponseDTO getLotById(Long id) {
        ParkingLot lot = lotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lot not found"));
        return LotResponseDTO.builder()
                .id(lot.getId())
                .name(lot.getName())
                .location(lot.getLocation())
                .totalSlots(lot.getTotalSlots())
                .createdAt(lot.getCreatedAt())
                .build();
    }

    public LotResponseDTO getLotByName(String name) {
        ParkingLot lot = lotRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Lot not found"));
        return LotResponseDTO.builder()
                .id(lot.getId())
                .name(lot.getName())
                .location(lot.getLocation())
                .totalSlots(lot.getTotalSlots())
                .createdAt(lot.getCreatedAt())
                .build();
    }

    public void deleteLot(Long id) {
        if (!lotRepository.existsById(id)) {
            throw new RuntimeException("Lot not found");
        }
        lotRepository.deleteById(id);
    }

    public LotResponseDTO updateLot(Long id, LotCreationDTO request) {
        ParkingLot lot = lotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lot not found"));
        lot.setName(request.getName());
        lot.setLocation(request.getLocation());
        lot.setStandardSlots(request.getStandardSlots());
        lot.setBikeSlots(request.getBikeSlots());
        lot.setEvSlots(request.getEvSlots());
        ParkingLot updatedLot = lotRepository.save(lot);
        return LotResponseDTO.builder()
                .id(updatedLot.getId())
                .name(updatedLot.getName())
                .location(updatedLot.getLocation())
                .totalSlots(updatedLot.getTotalSlots())
                .createdAt(updatedLot.getCreatedAt())
                .build();
    }
}
