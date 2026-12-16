package com.nd2k.follow_up.stock.core.port.in;

import com.nd2k.follow_up.stock.core.domain.StockEntry;
import java.time.LocalDate;
import java.util.List;

public interface StockUseCases {
    StockEntry create(Long babyId, LocalDate extractionDate, Integer volumeMl, Integer referenceNumber, Integer drawerId, Long userId);
    List<StockEntry> listForBaby(Long babyId, Long userId);
    void delete(Long babyId, Long entryId, Long userId);
}