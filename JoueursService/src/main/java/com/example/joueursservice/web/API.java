package com.example.joueursservice.web;

import com.example.joueursservice.dtos.RequestJoueurDto;
import com.example.joueursservice.dtos.ResponseJoueurDto;
import com.example.joueursservice.entity.Joueur;
import com.example.joueursservice.service.JoueurServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/joueurs")
public class API {
    private JoueurServiceImpl  joueurService;

    public API(JoueurServiceImpl joueurService) {
        this.joueurService = joueurService;
    }

    @PostMapping
    public ResponseEntity<ResponseJoueurDto> ADD_Joueur(@RequestBody RequestJoueurDto requestJoueurDto) {
        ResponseJoueurDto responseJoueurDto = joueurService.ADD_Joueur(requestJoueurDto);
        return ResponseEntity.ok(responseJoueurDto);
    }

    @GetMapping
    public ResponseEntity<List<ResponseJoueurDto>> GET_ALL_Joueur() {
        List<ResponseJoueurDto> responseJoueurDtos = joueurService.GetAllJoueurs();
        return ResponseEntity.ok(responseJoueurDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseJoueurDto> GetByID(@PathVariable Long id) {
        ResponseJoueurDto responseJoueurDto = joueurService.GET_JoueurById(id);
        return ResponseEntity.ok(responseJoueurDto);
    }

    @PutMapping
    public ResponseEntity<ResponseJoueurDto> UpdateJoueur(@PathVariable Long id,@RequestBody RequestJoueurDto requestJoueurDto) {
        ResponseJoueurDto responseJoueurDto = joueurService.UpdateJoueur(id,  requestJoueurDto);
        return ResponseEntity.ok(responseJoueurDto);
    }

    @DeleteMapping
    public ResponseEntity DeleteJoueur(@PathVariable Long id) {
       joueurService.deleteJoueurById(id);
       return ResponseEntity.ok().build();
    }

    @GetMapping("/NombreTotalButs")
    public Integer NombreTotalButs() {
        return joueurService.NombreTotalButs();
    }

    @GetMapping("/SalaireTotale")
    public Double SalaireTotale() {
        return joueurService.SalaireTotale();
    }

    @GetMapping("/{id}/getButJoueurById")
    public Integer GetButJoueurById(@PathVariable Long id) {
        return joueurService.getButJoueurById(id);
    }

    @GetMapping("/MeilleurBut")
    public Integer MeilleurBut() {
        return joueurService.MeilleurBut();
    }

    @GetMapping("/trieJoueurs")
    public List<Joueur> trieJoueurs() {
         List<Joueur> joueurs = joueurService.findJoueurByNombreButMarque();
         return joueurs;
    }
}
