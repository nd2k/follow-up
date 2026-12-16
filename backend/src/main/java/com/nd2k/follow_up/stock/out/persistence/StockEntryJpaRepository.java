package com.nd2k.follow_up.stock.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StockEntryJpaRepository extends JpaRepository<StockEntryEntity, Long> {
    List<StockEntryEntity> findByBabyIdOrderByExtractionDateDesc(Long babyId);
}