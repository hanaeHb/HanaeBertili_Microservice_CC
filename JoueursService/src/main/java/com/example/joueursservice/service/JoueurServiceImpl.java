package com.example.joueursservice.service;

import com.example.joueursservice.dtos.RequestJoueurDto;
import com.example.joueursservice.dtos.ResponseJoueurDto;
import com.example.joueursservice.entity.Joueur;
import com.example.joueursservice.mapper.JoueurMapper;
import com.example.joueursservice.repository.JoueurRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JoueurServiceImpl implements JoueurService {

    JoueurRepository joueurRepository;
    JoueurMapper  joueurMapper;

    public JoueurServiceImpl(JoueurRepository joueurRepository,  JoueurMapper joueurMapper) {
        this.joueurRepository = joueurRepository;
        this.joueurMapper = joueurMapper;
    }

    @Override
    public ResponseJoueurDto ADD_Joueur(RequestJoueurDto requestJoueurDto) {
        Joueur joueur = joueurMapper.DTO_TO_Entity(requestJoueurDto);
        Joueur joueurSaved = joueurRepository.save(joueur);
        return joueurMapper.Entity_TO_DTO(joueurSaved);
    }

    @Override
    public List<ResponseJoueurDto> GetAllJoueurs() {
        List<Joueur> joueurs = joueurRepository.findAll();
        List<ResponseJoueurDto> responseJoueurDtos = new ArrayList<>();
        for (Joueur joueur : joueurs) {
            responseJoueurDtos.add(joueurMapper.Entity_TO_DTO(joueur));
        }
        return responseJoueurDtos;
    }

    @Override
    public ResponseJoueurDto GET_JoueurById(Long id) {
       Joueur joueur = joueurRepository.findById(id).orElseThrow();
       return joueurMapper.Entity_TO_DTO(joueur);
    }

    @Override
    public ResponseJoueurDto UpdateJoueur(Long id, RequestJoueurDto requestJoueurDto) {
        Joueur newJoueur =  joueurMapper.DTO_TO_Entity(requestJoueurDto);
        Joueur joueur = joueurRepository.findById(id).orElseThrow();

        if(newJoueur.getNom() !=null){
            joueur.setNom(newJoueur.getNom());
        }
        if(newJoueur.getPrenom() !=null){
            joueur.setPrenom(newJoueur.getPrenom());
        }
        if (newJoueur.getPositionTerrain()!=null){
            joueur.setPositionTerrain(newJoueur.getPositionTerrain());
        }
        if(newJoueur.getSalaire()!=null){
            joueur.setSalaire(newJoueur.getSalaire());
        }
        if (newJoueur.getNombreButMarque()!=null){
            joueur.setNombreButMarque(newJoueur.getNombreButMarque());
        }
        joueurRepository.save(joueur);
        return joueurMapper.Entity_TO_DTO(joueur);
    }

    @Override
    public void deleteJoueurById(Long id) {
        Joueur joueur = joueurRepository.findById(id).orElseThrow();
        joueurRepository.delete(joueur);
    }

    @Override
    public Integer getButJoueurById(Long id) {
        Joueur joueur = joueurRepository.findById(id).orElseThrow();
        Integer NombreBut;
        NombreBut = joueur.getNombreButMarque();
        return NombreBut;
    }

    @Override
    public List<Joueur> findJoueurByNombreButMarque() {
       List<Joueur> joueurs = joueurRepository.findAll();
       return joueurs.stream().toList();
    }

    @Override
    public Integer MeilleurBut() {
        Integer MeilleurBut;
        MeilleurBut = joueurRepository.findJoueurByNombreButMarqueMax().getNombreButMarque();
        return MeilleurBut;
    }

    @Override
    public Integer NombreTotalButs() {
        Integer NombreBut;
        NombreBut = joueurRepository.findJoueurByNombreButMarque().getNombreButMarque();
        return NombreBut;
    }

    /*autre methode
    @Override
    public Integer NombreTotalButs() {
       List<Joueur> joueurs = joueurRepository.findAll();
        Integer NombreTotalButs = 0;
        for (Joueur joueur : joueurs) {
            NombreTotalButs += joueur.getNombreButMarque();}
            return NombreTotalButs;  */


    @Override
    public Double SalaireTotale() {
        Double salaire;
        salaire =  joueurRepository.findJoueurBySalaire().getSalaire();
        return salaire;
    }

    /*autre methode
    @Override
    public Double SalaireTotale() {
        List<Joueur> joueurs = joueurRepository.findAll();
        Double SalaireTotal = 0.0;
        for (Joueur joueur : joueurs) {
           SalaireTotal += joueur.getSalaire();
        }
        return SalaireTotal;
    }*/
}
