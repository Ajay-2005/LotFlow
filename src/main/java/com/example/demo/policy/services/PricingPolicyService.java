package com.example.demo.policy.services;

import com.example.demo.policy.models.PricingPolicy;
import com.example.demo.policy.repository.PricingPolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.demo.parking.model.Slot.SlotCategory;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PricingPolicyService {

    private final PricingPolicyRepository pricingPolicyRepository;

    public PricingPolicy create(PricingPolicy policy) {

        validatePolicy(policy);

        return pricingPolicyRepository.save(policy);
    }

    public void updateActiveStatus(Long id, boolean active) {
        PricingPolicy policy = getById(id);
        policy.setIsActive(active);
    }

    @Transactional(readOnly = true)
    public PricingPolicy getById(Long id) {
        return pricingPolicyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pricing policy not found"));
    }
    @Transactional(readOnly = true)
    public PricingPolicy resolvePricing(
                                        SlotCategory slotCategory,
                                        LocalTime currentTime) {

        List<PricingPolicy> activePolicies =
                pricingPolicyRepository
                        .findBySlotCategoryAndIsActiveTrue(slotCategory);

        if (activePolicies.isEmpty()) {
            throw new IllegalStateException("No active pricing policy configured");
        }


        for (PricingPolicy policy : activePolicies) {
            if (isWithinWindow(policy, currentTime)) {
                return policy;
            }
        }

        for (PricingPolicy policy : activePolicies) {
            if (policy.getStartTime() == null && policy.getEndTime() == null) {
                return policy;
            }
        }

        throw new IllegalStateException("No default pricing policy found");
    }
    private void validatePolicy(PricingPolicy policy) {

        if (policy.getPricePerHour() < 0) {
            throw new IllegalArgumentException("Price per hour cannot be negative");
        }

        if ((policy.getStartTime() != null && policy.getEndTime() == null) ||
            (policy.getStartTime() == null && policy.getEndTime() != null)) {
            throw new IllegalArgumentException("Both start and end time must be set together");
        }

        if (policy.getStartTime() != null &&
                policy.getEndTime().isBefore(policy.getStartTime())) {
            throw new IllegalArgumentException("End time must be after start time");
        }
    }
    private boolean isWithinWindow(PricingPolicy policy, LocalTime time) {

        if (policy.getStartTime() == null || policy.getEndTime() == null) {
            return false;
        }

        return !time.isBefore(policy.getStartTime()) &&
               !time.isAfter(policy.getEndTime());
    }
}