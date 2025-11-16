package com.architectures.tp2graphql.service;

import com.architectures.tp2graphql.entities.Centre;
import com.architectures.tp2graphql.entities.Etudiant;
import com.architectures.tp2graphql.repositories.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentreService {
    @Autowired
    CentreRepository centreRepository;
    public List<Etudiant> getCentres() {
        return centreRepository.findAll();
    }
    public Centre getCentre(Long id){
        return centreRepository.findById(id).orElse(null);
    }
