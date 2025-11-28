package com.example.joueursservice.repository;

import com.example.joueursservice.entity.Joueur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface JoueurRepository extends JpaRepository<Joueur,Long> {

    @Query("select COUNT (nombreButMarque) from Joueur")
    Joueur findJoueurByNombreButMarque();

    @Query("select COUNT (salaire) from Joueur ")
    Joueur findJoueurBySalaire();

    @Query("select max(nombreButMarque) from Joueur ")
    Joueur findJoueurByNombreButMarqueMax();


}
