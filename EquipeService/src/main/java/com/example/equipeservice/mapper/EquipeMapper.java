package com.example.equipeservice.mapper;

import com.example.equipeservice.dto.RequestEquipeDto;
import com.example.equipeservice.dto.ResponseEquipeDto;
import com.example.equipeservice.entity.Equipe;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class EquipeMapper {

    public Equipe DTO_TO_ENTITY(RequestEquipeDto requestEquipeDto){
        Equipe equipe = new Equipe();
        BeanUtils.copyProperties(requestEquipeDto, equipe);
        return equipe;
    }

    public ResponseEquipeDto Entity_TO_DTO(Equipe equipe) {
        ResponseEquipeDto responseEquipeDto = new ResponseEquipeDto();
        BeanUtils.copyProperties(equipe, responseEquipeDto);
        return responseEquipeDto;
    }
}
