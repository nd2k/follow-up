package com.nd2k.follow_up.stock.core.domain;

import java.time.LocalDate;

public class StockEntry {

    private final Long id;
    private final Long babyId;
    private final LocalDate extractionDate;
    private final Integer volumeMl;
    private final Integer referenceNumber;
    private final Integer drawerId;

    private StockEntry(Long id, Long babyId, LocalDate extractionDate, Integer volumeMl, Integer referenceNumber, Integer drawerId) {
        this.id = id;
        this.babyId = babyId;
        this.extractionDate = extractionDate;
        this.volumeMl = volumeMl;
        this.referenceNumber = referenceNumber;
        this.drawerId = drawerId;
    }

    public static StockEntry create(Long babyId, LocalDate extractionDate, Integer volumeMl, Integer referenceNumber, Integer drawerId) {
        return new StockEntry(null, babyId, extractionDate, volumeMl, referenceNumber, drawerId);
    }

    public static StockEntry reconstitute(Long id, Long babyId, LocalDate extractionDate, Integer volumeMl, Integer referenceNumber, Integer drawerId) {
        return new StockEntry(id, babyId, extractionDate, volumeMl, referenceNumber, drawerId);
    }

    public Long getId() { return id; }
    public Long getBabyId() { return babyId; }
    public LocalDate getExtractionDate() { return extractionDate; }
    public Integer getVolumeMl() { return volumeMl; }
    public Integer getReferenceNumber() { return referenceNumber; }
    public Integer getDrawerId() { return drawerId; }
}