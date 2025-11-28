package com.example.equipeservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ResponseEquipeDto {
    private Long nombreSerie;
    private String code;
    private String libelle;
}
