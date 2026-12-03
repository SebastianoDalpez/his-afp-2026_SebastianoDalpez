package com.sio.backend.resources.patient;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record patientDTO(
    @NotNull 
    @Schema(
        description = "nome del paziente da gestire",
        example = "Mario",
        requiredMode = Schema.RequiredMode.REQUIRED,
        pattern = "[a-zA-Z]+$"
    )
    String nome,
    
    @NotNull 
    @Schema(
        description = "cognome del paziente da gestire",
        example = "Rossi",
        requiredMode = Schema.RequiredMode.REQUIRED,
        pattern = "[a-zA-Z]+$"
    )
    String cognome,
    
    @NotNull 
    @Schema(
        description = "Data di nascita del paziente da gestire",
        example = "1990-01-01",
        requiredMode = Schema.RequiredMode.REQUIRED,
        pattern = "\\d{4}-\\d{2}-\\d{2}$"
    )
    LocalDate dataDiNascita,
    
    @NotNull 
    @Schema(
        description = " sesso del paziente da gestire",
        example = "M",
        requiredMode = Schema.RequiredMode.REQUIRED,
        pattern = "[M,F]$"
    )
    patientSex sex,
    
    @NotNull 
    @Schema(
        description = "Codice fiscale del paziente da gestire",
        example = "RSSMRA85A01H501C",
        requiredMode = Schema.RequiredMode.REQUIRED,
        pattern = "[a-zA-Z0-9]{16}$"
    )
    String codiceFiscale
) {

}
