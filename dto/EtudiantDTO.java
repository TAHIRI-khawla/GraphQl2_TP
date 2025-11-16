package com.architectures.tp2graphql.dto;


import com.architectures.tp2graphql.enums.Genre;

public record EtudiantDTO (
        String nom,
        String prenom,
        Genre genre,
        Long centreId
){  }