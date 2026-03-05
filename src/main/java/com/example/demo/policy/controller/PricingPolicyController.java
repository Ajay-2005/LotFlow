package com.example.demo.policy.controller;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.example.demo.policy.dto.*;
import com.example.demo.policy.models.PricingPolicy;
import com.example.demo.policy.services.PricingPolicyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pricing-policies")
@RequiredArgsConstructor
public class PricingPolicyController {

    private final PricingPolicyService pricingPolicyService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PricingPolicyResponseDTO> create(
            @Valid @RequestBody PricingPolicyRequestDTO request) {
        
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Roles: " + authentication.getAuthorities());


        PricingPolicy policy = PricingPolicy.builder()
                .slotCategory(request.getSlotCategory())
                .pricePerHour(request.getPricePerHour())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .isActive(request.getIsActive() == null ? true : request.getIsActive())
                .build();

        PricingPolicy saved = pricingPolicyService.create(policy);

        return ResponseEntity.ok(toResponse(saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PricingPolicyResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                toResponse(pricingPolicyService.getById(id))
        );
    }

    @PostMapping("/resolve")
    @PreAuthorize(" hasRole('ADMIN')")
    public ResponseEntity<PricingPolicyResponseDTO> resolvePricing(
            @Valid @RequestBody ResolvePricingRequestDTO request) {

        PricingPolicy policy = pricingPolicyService.resolvePricing(
                request.getSlotCategory(),
                request.getCurrentTime()
        );
 
        return ResponseEntity.ok(toResponse(policy));
    }


    @PatchMapping("/{id}/active")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> updateActiveStatus(
            @PathVariable Long id,
            @RequestParam boolean active) {

        pricingPolicyService.updateActiveStatus(id, active);
        return ResponseEntity.noContent().build();
    }

    private PricingPolicyResponseDTO toResponse(PricingPolicy policy) {
        return PricingPolicyResponseDTO.builder()
                .id(policy.getId())
                .slotCategory(policy.getSlotCategory())
                .pricePerHour(policy.getPricePerHour())
                .startTime(policy.getStartTime())
                .endTime(policy.getEndTime())
                .isActive(policy.getIsActive())
                .createdAt(policy.getCreatedAt())
                .build();
    }
    
}