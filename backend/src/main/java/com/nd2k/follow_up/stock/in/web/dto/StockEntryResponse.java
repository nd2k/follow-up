package com.nd2k.follow_up.stock.in.web.dto;

import com.nd2k.follow_up.stock.core.domain.StockEntry;

import java.time.LocalDate;

public record StockEntryResponse(Long id, Long babyId, LocalDate extractionDate, Integer volumeMl, Integer referenceNumber, Integer drawerId) {
    public static StockEntryResponse from(StockEntry entry) {
        return new StockEntryResponse(entry.getId(), entry.getBabyId(), entry.getExtractionDate(), entry.getVolumeMl(), entry.getReferenceNumber(), entry.getDrawerId());
    }
}