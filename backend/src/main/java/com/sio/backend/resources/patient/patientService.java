package com.sio.backend.resources.patient;


import org.springframework.stereotype.Service;

@Service
public class patientService {
    /**
     * Inizializzazione del Service 
     */
    private final patientRepository repo;
    private final patientMapper mapper;

    public patientService(patientRepository repo, patientMapper mapper){
        this.repo = repo;
        this.mapper = mapper;
    }



     
     
    /**
     * Implementazione dei metodi CRUD per salvare, recuperare, modificare ed eliminare pazienti
    */
    
}

