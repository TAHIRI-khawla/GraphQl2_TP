package com.architectures.tp2graphql.repositories;

import com.architectures.tp2graphql.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant,Long>
{
}
