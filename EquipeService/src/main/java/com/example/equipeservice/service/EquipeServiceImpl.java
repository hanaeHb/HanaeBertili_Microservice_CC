package com.example.equipeservice.service;

import com.example.equipeservice.dto.RequestEquipeDto;
import com.example.equipeservice.dto.ResponseEquipeDto;
import com.example.equipeservice.entity.Equipe;
import com.example.equipeservice.mapper.EquipeMapper;
import com.example.equipeservice.repository.EquipeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EquipeServiceImpl implements EquipeService{
    EquipeRepository equipeRepository;
    EquipeMapper equipeMapper;

    public EquipeServiceImpl(EquipeRepository equipeRepository,  EquipeMapper equipeMapper) {
        this.equipeRepository = equipeRepository;
        this.equipeMapper = equipeMapper;
    }

    @Override
    public ResponseEquipeDto ADD_Equipe(RequestEquipeDto requestEquipeDto) {
       Equipe equipe = equipeMapper.DTO_TO_ENTITY(requestEquipeDto);
       Equipe equipeSaved = equipeRepository.save(equipe);
       return equipeMapper.Entity_TO_DTO(equipeSaved);
    }

    @Override
    public List<ResponseEquipeDto> GET_ALLEQUIPE() {
        List<Equipe> equipes = equipeRepository.findAll();
        List<ResponseEquipeDto> responseEquipeDtos = new ArrayList<>();
        for(Equipe equipe : equipes){
            responseEquipeDtos.add(equipeMapper.Entity_TO_DTO(equipe));
        }
        return responseEquipeDtos;
    }

    @Override
    public ResponseEquipeDto GETEQUIPE_BY_ID(Long id) {
        Equipe equipe = equipeRepository.findById(id).orElseThrow();
        return equipeMapper.Entity_TO_DTO(equipe);
    }

    @Override
    public ResponseEquipeDto UPDATE_EQUIPE(Long id, RequestEquipeDto requestEquipeDto) {
        Equipe newEquipe = equipeMapper.DTO_TO_ENTITY(requestEquipeDto);
        Equipe equipe = equipeRepository.findById(id).orElseThrow();
        if(newEquipe.getCode()!=null){
            equipe.setCode(newEquipe.getCode());
        }
        if (newEquipe.getLibelle()!=null){
            equipe.setLibelle(newEquipe.getLibelle());
        }
        equipeRepository.save(equipe);
        return equipeMapper.Entity_TO_DTO(equipe);
    }

    @Override
    public void deleteEquipe(Long id) {
        Equipe equipe = equipeRepository.findById(id).orElseThrow();
        equipeRepository.delete(equipe);
    }
}
