package com.example.joueursservice.mapper;

import com.example.joueursservice.dtos.RequestJoueurDto;
import com.example.joueursservice.dtos.ResponseJoueurDto;
import com.example.joueursservice.entity.Joueur;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class JoueurMapper {

    private RestTemplate restTemplate;

    public Joueur DTO_TO_Entity(RequestJoueurDto  requestJoueurDto){
        Joueur joueur = new Joueur();
        BeanUtils.copyProperties(requestJoueurDto, joueur);
        return joueur;
    }

    public ResponseJoueurDto Entity_TO_DTO(Joueur joueur){
        ResponseJoueurDto responseJoueurDto = new ResponseJoueurDto();

        if(joueur.getEquipeNombSerie()!=null){
            try {
                EquipeResponse equipeResponse =
                        restTemplate.getForObject("http//localhost:8089/v1/joueurs"+joueur.getEquipeNombSerie(),
                                EquipeResponse.class);
                if(equipeResponse!=null){
                    responseJoueurDto.setCode(equipeResponse.getCode());
                    responseJoueurDto.setLibelle(equipeResponse.getLibelle());
                }

            }catch (Exception e){
                responseJoueurDto.setCode("erreur");
                responseJoueurDto.setLibelle("erreur");
            }
        }
        BeanUtils.copyProperties(joueur, responseJoueurDto);
        return responseJoueurDto;
    }

    static class EquipeResponse {
        private Long nombreSerie;
        private String code;
        private String libelle;
        public Long getNombreSerie() {
            return nombreSerie;
        }
        public void setNombreSerie(Long nombreSerie) {
            this.nombreSerie = nombreSerie;
        }
        public String getCode() {
            return code;
        }
        public void setCode(String code) {
            this.code = code;
        }
        public String getLibelle() {
            return libelle;
        }
        public void setLibelle(String libelle) {
            this.libelle = libelle;
        }
    }
}
