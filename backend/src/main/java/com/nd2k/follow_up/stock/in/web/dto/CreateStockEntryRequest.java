package com.nd2k.follow_up.stock.in.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record CreateStockEntryRequest(
    @NotNull(message = "La date d'extraction est requise") LocalDate extractionDate,
    @NotNull(message = "Le volume est requis") @Positive(message = "Le volume doit être positif") Integer volumeMl,
    @NotNull(message = "Le numéro de référence est requis") @Positive(message = "Le numéro de référence doit être positif") Integer referenceNumber,
    @NotNull(message = "Le tiroir est requis") @Positive(message = "Le tiroir doit être positif") Integer drawerId
) {}