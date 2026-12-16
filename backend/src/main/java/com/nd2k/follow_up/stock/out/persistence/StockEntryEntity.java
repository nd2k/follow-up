package com.nd2k.follow_up.stock.out.persistence;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "stock_entries")
public class StockEntryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long babyId;

    @Column(nullable = false)
    private LocalDate extractionDate;

    @Column(nullable = false)
    private Integer volumeMl;

    @Column(nullable = false)
    private Integer referenceNumber;

    @Column(name = "drawer_id")
    private Integer drawerId;

    @SuppressWarnings("unused")
    protected StockEntryEntity() {}

    public StockEntryEntity(Long id, Long babyId, LocalDate extractionDate, Integer volumeMl, Integer referenceNumber, Integer drawerId) {
        this.id = id;
        this.babyId = babyId;
        this.extractionDate = extractionDate;
        this.volumeMl = volumeMl;
        this.referenceNumber = referenceNumber;
        this.drawerId = drawerId;
    }

    public Long getId() { return id; }
    public Long getBabyId() { return babyId; }
    public LocalDate getExtractionDate() { return extractionDate; }
    public Integer getVolumeMl() { return volumeMl; }
    public Integer getReferenceNumber() { return referenceNumber; }
    public Integer getDrawerId() { return drawerId; }
}