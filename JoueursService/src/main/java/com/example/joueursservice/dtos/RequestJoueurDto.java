package com.example.joueursservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RequestJoueurDto {

    private String nom;
    private String prenom;
    private String positionTerrain;
    private Double salaire;
    private Integer nombreButMarque;
    private Long EquipeNombSerie;
}
