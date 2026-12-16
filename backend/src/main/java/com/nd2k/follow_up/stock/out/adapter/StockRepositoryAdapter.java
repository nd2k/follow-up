package com.nd2k.follow_up.stock.out.adapter;

import com.nd2k.follow_up.stock.core.domain.StockEntry;
import com.nd2k.follow_up.stock.core.port.out.StockRepositoryPort;
import com.nd2k.follow_up.stock.out.persistence.StockEntryJpaRepository;
import com.nd2k.follow_up.stock.out.utils.StockEntryMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class StockRepositoryAdapter implements StockRepositoryPort {

    private final StockEntryJpaRepository jpaRepository;

    public StockRepositoryAdapter(StockEntryJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public StockEntry save(StockEntry entry) {
        return StockEntryMapper.toDomain(jpaRepository.save(StockEntryMapper.toEntity(entry)));
    }

    @Override
    public List<StockEntry> findByBabyId(Long babyId) {
        return jpaRepository.findByBabyIdOrderByExtractionDateDesc(babyId).stream()
            .map(StockEntryMapper::toDomain)
            .toList();
    }

    @Override
    public Optional<StockEntry> findById(Long id) {
        return jpaRepository.findById(id).map(StockEntryMapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}