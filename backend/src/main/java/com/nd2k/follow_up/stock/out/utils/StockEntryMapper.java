package com.nd2k.follow_up.stock.out.utils;

import com.nd2k.follow_up.stock.core.domain.StockEntry;
import com.nd2k.follow_up.stock.out.persistence.StockEntryEntity;

public class StockEntryMapper {

    public static StockEntry toDomain(StockEntryEntity entity) {
        return StockEntry.reconstitute(
            entity.getId(),
            entity.getBabyId(),
            entity.getExtractionDate(),
            entity.getVolumeMl(),
            entity.getReferenceNumber(),
            entity.getDrawerId()
        );
    }

    public static StockEntryEntity toEntity(StockEntry domain) {
        return new StockEntryEntity(
            domain.getId(),
            domain.getBabyId(),
            domain.getExtractionDate(),
            domain.getVolumeMl(),
            domain.getReferenceNumber(),
            domain.getDrawerId()
        );
    }
}