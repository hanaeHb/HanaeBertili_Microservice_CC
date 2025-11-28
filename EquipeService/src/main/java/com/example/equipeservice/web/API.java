package com.example.equipeservice.web;

import com.example.equipeservice.dto.RequestEquipeDto;
import com.example.equipeservice.dto.ResponseEquipeDto;
import com.example.equipeservice.service.EquipeServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/equipes")
public class API {

    private EquipeServiceImpl  equipeService;

    public API(EquipeServiceImpl equipeService) {
        this.equipeService = equipeService;
    }

    @PostMapping
    public ResponseEntity<ResponseEquipeDto> ADD_EQUIPE(@RequestBody RequestEquipeDto requestEquipeDto) {
        ResponseEquipeDto responseEquipeDto = equipeService.ADD_Equipe(requestEquipeDto);
        return ResponseEntity.ok(responseEquipeDto);
    }

    @GetMapping
    public ResponseEntity<List<ResponseEquipeDto>> GETALLEQUIPE() {
        List<ResponseEquipeDto> responseEquipeDtos = equipeService.GET_ALLEQUIPE();
        return ResponseEntity.ok(responseEquipeDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseEquipeDto> GET_EQUIPE_BY_ID(@PathVariable Long id) {
        ResponseEquipeDto responseEquipeDto = equipeService.GETEQUIPE_BY_ID(id);
        return ResponseEntity.ok(responseEquipeDto);
    }

    @PutMapping
    public ResponseEntity<ResponseEquipeDto> UPDATEEQUIPE(@PathVariable Long id, @RequestBody RequestEquipeDto requestEquipeDto) {
        ResponseEquipeDto responseEquipeDto = equipeService.UPDATE_EQUIPE(id, requestEquipeDto);
        return ResponseEntity.ok(responseEquipeDto);
    }

    @DeleteMapping
    public ResponseEntity DELETEEQUIPE_BY_ID(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
        return ResponseEntity.ok().build();
    }
}
