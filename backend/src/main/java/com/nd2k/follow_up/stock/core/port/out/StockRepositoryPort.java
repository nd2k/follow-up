package com.nd2k.follow_up.stock.core.port.out;

import com.nd2k.follow_up.stock.core.domain.StockEntry;
import java.util.List;
import java.util.Optional;

public interface StockRepositoryPort {
    StockEntry save(StockEntry entry);
    List<StockEntry> findByBabyId(Long babyId);
    Optional<StockEntry> findById(Long id);
    void deleteById(Long id);
}