package com.example.demo.parking.service;
import java.util.List;

import org.springframework.stereotype.Service;
import com.example.demo.parking.repository.ParkingSlotRepository;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import com.example.demo.parking.model.Slot;

@Service
@RequiredArgsConstructor
public class ParkingSlotService {
    private final ParkingSlotRepository slotRepository;

    public Slot allocateSlot(Long lotId, Slot.SlotCategory category) {
        Slot slot= slotRepository.findFirstByLotIdAndCategoryAndStatus(lotId, category, Slot.SlotStatus.FREE)
                .orElseThrow(() -> new RuntimeException("No free slot available"));
        slot.setStatus(Slot.SlotStatus.RESERVED);
        return slotRepository.save(slot);
    }
    public void releaseSlot(Long slotId) {
        Slot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
        slot.setStatus(Slot.SlotStatus.FREE);
        slotRepository.save(slot);
    }
    
    public Slot occupySlot(Long slotId) {
        Slot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
        if (slot.getStatus() != Slot.SlotStatus.RESERVED) {
            throw new RuntimeException("Slot is not reserved");
        }
        slot.setStatus(Slot.SlotStatus.OCCUPIED);
        return slotRepository.save(slot);
    }
    
    @Transactional(readOnly = true)
    public Boolean isSlotAvailable(Long lotId, Slot.SlotCategory category) {
        return slotRepository.findFirstByLotIdAndCategoryAndStatus(lotId, category, Slot.SlotStatus.FREE).isPresent();
    }

    @Transactional(readOnly = true)
    public List<Slot> getAvailableSlots(Long lotId, Slot.SlotCategory category) {
        return slotRepository.findAll().stream()
                .filter(slot -> slot.getLot().getId().equals(lotId) &&
                        slot.getCategory() == category &&
                        slot.getStatus() == Slot.SlotStatus.FREE)
                .toList();
    }
}





