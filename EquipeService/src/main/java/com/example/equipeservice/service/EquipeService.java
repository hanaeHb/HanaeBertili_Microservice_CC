package com.example.equipeservice.service;

import com.example.equipeservice.dto.RequestEquipeDto;
import com.example.equipeservice.dto.ResponseEquipeDto;
import com.example.equipeservice.entity.Equipe;

import java.util.List;

public interface EquipeService {
    ResponseEquipeDto ADD_Equipe(RequestEquipeDto requestEquipeDto);
    List<ResponseEquipeDto> GET_ALLEQUIPE();
    ResponseEquipeDto GETEQUIPE_BY_ID(Long id);
    ResponseEquipeDto UPDATE_EQUIPE(Long id, RequestEquipeDto requestEquipeDto);
    void deleteEquipe(Long id);
}
