package com.example.ncapaslaboratorio1.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;


@Data
@AllArgsConstructor
@Builder
public class Pokemon {

    private int id;
    private String nombre;
    private List<String> tipo;
    private List<String> debilidades;
    private List<String> ubicaciones;
    private List<String> regiones;
}
