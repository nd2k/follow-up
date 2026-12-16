package com.nd2k.follow_up.baby.core.service;

import com.nd2k.follow_up.baby.core.port.out.BabyAccessRepositoryPort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class BabySecurity {

    private final BabyAccessRepositoryPort babyAccessRepositoryPort;

    public BabySecurity(BabyAccessRepositoryPort babyAccessRepositoryPort) {
        this.babyAccessRepositoryPort = babyAccessRepositoryPort;
    }

    /**
     * Check if the authenticated user has access to the specified baby.
     * This checks the user_baby junction table to verify the user has access to this baby.
     */
    public boolean canAccess(Long babyId, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        
        // Extract user ID from authentication (assuming it's stored as the principal name)
        try {
            Long userId = Long.parseLong(authentication.getName());
            return babyAccessRepositoryPort.hasAccess(userId, babyId);
        } catch (NumberFormatException e) {
            // If we can't parse the user ID, deny access
            return false;
        }
    }
}