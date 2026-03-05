package com.example.demo.parking.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.parking.model.Slot;
import java.util.Optional;

@Repository
public interface ParkingSlotRepository extends JpaRepository<Slot, Long> {
    Optional<Slot> findFirstByLotIdAndCategoryAndStatus(Long lotId, Slot.SlotCategory category, Slot.SlotStatus status);

}