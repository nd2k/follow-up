package com.nd2k.follow_up.stock.core.service;

import com.nd2k.follow_up.stock.core.domain.StockEntry;
import com.nd2k.follow_up.stock.core.port.in.StockUseCases;
import com.nd2k.follow_up.stock.core.port.out.StockRepositoryPort;
import com.nd2k.follow_up.feed.core.port.out.BabyAccessCheckPort;
import com.nd2k.follow_up.feed.core.domain.exception.UnauthorizedFeedAccessException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StockService implements StockUseCases {

    private final StockRepositoryPort stockRepositoryPort;
    private final BabyAccessCheckPort babyAccessCheckPort;

    public StockService(StockRepositoryPort stockRepositoryPort,
                        BabyAccessCheckPort babyAccessCheckPort) {
        this.stockRepositoryPort = stockRepositoryPort;
        this.babyAccessCheckPort = babyAccessCheckPort;
    }

    private void checkAccess(Long userId, Long babyId) {
        if (!babyAccessCheckPort.hasAccess(userId, babyId)) {
            throw new UnauthorizedFeedAccessException(babyId);
        }
    }

    @Override
    public StockEntry create(Long babyId, LocalDate extractionDate, Integer volumeMl, Integer referenceNumber, Integer drawerId, Long userId) {
        checkAccess(userId, babyId);
        StockEntry entry = StockEntry.create(babyId, extractionDate, volumeMl, referenceNumber, drawerId);
        return stockRepositoryPort.save(entry);
    }

    @Override
    public List<StockEntry> listForBaby(Long babyId, Long userId) {
        checkAccess(userId, babyId);
        return stockRepositoryPort.findByBabyId(babyId);
    }

    @Override
    public void delete(Long babyId, Long entryId, Long userId) {
        checkAccess(userId, babyId);
        stockRepositoryPort.deleteById(entryId);
    }
}