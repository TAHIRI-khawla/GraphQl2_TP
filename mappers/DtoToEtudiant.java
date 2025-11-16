package com.architectures.tp2graphql.mappers;

import com.architectures.tp2graphql.entities.Centre;
import com.architectures.tp2graphql.entities.Etudiant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DtoToEtudiant{
    @Autowired
    CentreRepositorycentreRepository;
    public  voidtoEtudiant(Etudiant et, EtudiantDTOdto) {
        Centre centre= centreRepository.findById(dto.centreId()).orElse(null);
        if (dto!= null) {
            BeanUtils.copyProperties(etudiantDTO,etudiant);
            et.setCentre(centre);
        }
    }
}