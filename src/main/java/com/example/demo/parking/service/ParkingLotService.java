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
                .totalSlots(request.getTotalSlots())
                .build();
        ParkingLot savedLot = lotRepository.save(lot);
        List<Slot> slots = new ArrayList<>();
        for (int i = 1; i <= request.getTotalSlots(); i++) {
            slots.add(
                    Slot.builder()
                            .lot(savedLot)
                            .slotNumber(i)
                            .status(Slot.SlotStatus.FREE)
                            .build()

          );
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
}