package com.architectures.tp2graphql.repositories;

import com.architectures.tp2graphql.entities.Centre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CentreRepository extends JpaRepository<Centre,Long> {
}
