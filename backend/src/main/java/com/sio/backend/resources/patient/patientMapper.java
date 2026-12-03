package com.sio.backend.resources.patient;

public class patientMapper {
    
  
    /**
     * 
     * Converte un'entità {@link patientEntity} nel rispettivo {@link patientDTO}.
     * @param patient DTO
     * @return patient Entity
     */
    public patientDTO toDTO(patient entity){
        if (entity == null) return null;
        
        return new patientDTO (
            entity.getNome(),
            entity.getCognome(),
            entity.getDataNascita(),
            entity.getSex(),
            entity.getCodiceFiscale()
        );
    }
    
    /**
     * Converte un {@link patientDTO} nella rispettiva {@link patient}.
     * @param patient DTO
     * @return patient Entity
    */
    public patient toEntity(patientDTO dto){
        if (dto == null) return null;
        
        patient entity = new patient();
        
        entity.setNome(dto.nome());
        entity.setCognome(dto.cognome());
        entity.setDataNascita(dto.dataDiNascita());
        entity.setSex(dto.sex());
        entity.setCodiceFiscale(dto.codiceFiscale());
        
        return entity;
    }
    
    

}
