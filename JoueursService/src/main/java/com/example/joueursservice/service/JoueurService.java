package com.example.joueursservice.service;

import com.example.joueursservice.dtos.RequestJoueurDto;
import com.example.joueursservice.dtos.ResponseJoueurDto;
import com.example.joueursservice.entity.Joueur;

import java.util.List;

public interface JoueurService {
    ResponseJoueurDto ADD_Joueur(RequestJoueurDto requestJoueurDto);
    List<ResponseJoueurDto> GetAllJoueurs();
    ResponseJoueurDto GET_JoueurById(Long id);
    ResponseJoueurDto UpdateJoueur(Long id, RequestJoueurDto requestJoueurDto);
    void deleteJoueurById(Long id);
    Integer getButJoueurById(Long id);
    List<Joueur> findJoueurByNombreButMarque();
    Integer MeilleurBut();
    Integer NombreTotalButs();
    Double SalaireTotale();
}
