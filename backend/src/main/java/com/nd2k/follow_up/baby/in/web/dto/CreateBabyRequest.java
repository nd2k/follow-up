package com.nd2k.follow_up.baby.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record CreateBabyRequest(
    @NotBlank(message = "Le nom du bébé est requis")
    String name,
    
    @NotNull(message = "La date de naissance est requise")
    LocalDate birthDate
) {}