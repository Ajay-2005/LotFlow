package com.example.demo.policy.repository;

import org.springframework.stereotype.Repository;
import com.example.demo.policy.models.PricingPolicy;
import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.parking.model.Slot.SlotCategory;

@Repository
public interface PricingPolicyRepository extends JpaRepository<PricingPolicy, Long> {

    Optional<PricingPolicy> findById(Long id);

    // Custom query method to find active policies by vehicle and slot type
    List<PricingPolicy> findBySlotCategoryAndIsActiveTrue(SlotCategory slotcCategory);
}