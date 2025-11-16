package com.architectures.tp2graphql.controllers;

import com.architectures.tp2graphql.entities.Centre;
import com.architectures.tp2graphql.entities.Etudiant;
import com.architectures.tp2graphql.service.CentreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EtudinatController {


    @Autowired
    EtudiantServiceetudiantService;
    @Autowired
    CentreService centreService;

    @QueryMapping
    public List<Centre> getAllCentres() {
        return centreService.getCentres();
    }

    @QueryMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getStudents();
    }

    @QueryMapping
    public Centre getCentreById(@Argument int id) {
        return centreService.getCentre(id);
    }

    @QueryMapping
    public Etudiant getEtudiantById(@Argument Long id) {
        return etudiantService.getEtudiant(id);
    }

    @MutationMapping
    public Etudiant addEtudiant(@Argument EtudiantDTOetudiantDTO) {
        return etudiantService.addEtudiant(etudiantDTO);
    }

    @MutationMapping
    public String deleteEtudiant(@Argument Long id) {
        return etudiantService.deleteEtudiant(id);
    }

    @MutationMapping
    public Etudiant updateEtudiant(@Argument Long id, @ArgumentEtudiantDTOetudiantDTO) {
        return etudiantService.updateEtudiant(id, etudiantDTO);
    }

    @SubscriptionMapping
    public Flux<Etudiant> etudiantAdded() {
        return etudiantService.getEtudiantAddedPublisher();
    }

    @SubscriptionMapping
    public Flux<Etudiant> etudiantMoved() {
        return etudiantService.etudiantMoved();

    }
}