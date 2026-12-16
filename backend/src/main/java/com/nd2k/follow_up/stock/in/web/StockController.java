package com.nd2k.follow_up.stock.in.web;

import com.nd2k.follow_up.baby.core.service.BabySecurity;
import com.nd2k.follow_up.stock.core.port.in.StockUseCases;
import com.nd2k.follow_up.stock.in.web.dto.CreateStockEntryRequest;
import com.nd2k.follow_up.stock.in.web.dto.StockEntryResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/babies/{babyId}/stock")
public class StockController {

    private final StockUseCases stockUseCases;
    private final BabySecurity babySecurity;

    public StockController(StockUseCases stockUseCases, BabySecurity babySecurity) {
        this.stockUseCases = stockUseCases;
        this.babySecurity = babySecurity;
    }

    private Long currentUserId(Authentication authentication) {
        return Long.parseLong(authentication.getName());
    }

    private void checkAccess(Long babyId, Authentication authentication) {
        if (!babySecurity.canAccess(babyId, authentication)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Accès refusé au bébé " + babyId);
        }
    }

    @GetMapping
    public List<StockEntryResponse> list(@PathVariable Long babyId, Authentication authentication) {
        checkAccess(babyId, authentication);
        Long userId = currentUserId(authentication);
        return stockUseCases.listForBaby(babyId, userId).stream()
                .map(StockEntryResponse::from)
                .toList();
    }

    @PostMapping
    public ResponseEntity<StockEntryResponse> create(@PathVariable Long babyId,
                                                     @Valid @RequestBody CreateStockEntryRequest request,
                                                     Authentication authentication) {
        checkAccess(babyId, authentication);
        Long userId = currentUserId(authentication);
        var entry = stockUseCases.create(babyId, request.extractionDate(), request.volumeMl(), request.referenceNumber(), request.drawerId(), userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(StockEntryResponse.from(entry));
    }

    @DeleteMapping("/{entryId}")
    public ResponseEntity<Void> delete(@PathVariable Long babyId,
                                       @PathVariable Long entryId,
                                       Authentication authentication) {
        checkAccess(babyId, authentication);
        Long userId = currentUserId(authentication);
        stockUseCases.delete(babyId, entryId, userId);
        return ResponseEntity.noContent().build();
    }
}