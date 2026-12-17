package com.sio.backend.resources.patient;

import java.time.Instant;
import java.time.LocalDate;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor 
@AllArgsConstructor 
@Getter 
@Setter 
@Table (name = "patient") 
@Schema (description = "Entità di persistenza per la registrazione e la gestione dei pazienti nel sistema SIO")
public class patient {
    
    /**
     * Dati della persona
     */
     
    @Size (max = 100)
    @NotNull 
    @Column (name = "nome", nullable = false, length = 100)
    @Schema(description = "nome del paziente da gestire")
    private String nome;
    
    @Size(max = 100)
    @NotNull 
    @Column(name = "cognome", nullable = false, length = 100)
    @Schema(description = "cognome del paziente da gestire")
    private String cognome;
    
    @NotNull
    @Column(name = "dataNascita", nullable = false)
    @Schema(description = "data di nascita del paziente da gestire")
    private LocalDate dataNascita;
    
    //@ColumnDefault('M')
    @NotNull
    /*
     * Con quest'annotazione si fa in modo che Hibernate vada a gestire quella colonna
     * come un vero enum PostgreSQL, non come una semplice stringa.
    */
    @JdbcTypeCode (SqlTypes.NAMED_ENUM)  //serve a indicare a Hibernate come persistere un enum Java nel database
    @Column(name = "sex", nullable = false)
    @Schema(description = "sesso del paziente da gestire; può essere valorizzato solo con 2 valori --> 'M' o 'F'")
    private patientSex sex;
    
    @Size(max = 16)
    @NotNull  
    @Column(name = "codiceFiscale", unique = true, nullable = false, length = 16)
    @Schema(description = "codice fiscale del paziente da gestire")
    private String codiceFiscale;
    
    
    
    /**
     * Dati sulla residenza della persona
    */
    @Size(max = 5)
    @Column(name = "provincia", length = 5)
    @Schema(description = "provincia di provenienza del paziente da gestire")
    private String provincia;
    
    @Size(max = 100)
    @Column(name = "comune", length = 100)
    @Schema(description = "comune di provenienza del paziente da gestire")
    private String comune;
    
    @Size(max = 255)
    @Column(name = "indirizzo_via", length = 255)
    @Schema(description = "indirizzo di residenza del paziente da gestire")
    private String indirizzo_via;
    
    @Size(max = 20)
    @Column(name = "indirizzo_civico", length = 20)
    @Schema(description = "numero civico del paziente da gestire")
    private String indirizzo_civico;
    
    
    /**
      * Dati per il DB
    */
    
    @Id 
    /*
     * Con quest'annotazione si lascia che sia 
     * il DB a gestire la generazione e l'incremento della PK 
    */
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    @Schema(description = "identificativo del paziente da gestire; valore non necessario all'utente.")
    private Integer id;
    
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    @Schema(description = "indica quando è stato inserito per la prima volta quel paziente dentro il database; valore non necessario all'utente.")
    private Instant createdAt;

    
}

