package com.example.ncapaslaboratorio1.services;

import com.example.ncapaslaboratorio1.domain.entities.Pokemon;
import com.example.ncapaslaboratorio1.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonServices {
    private final PokemonRepository pokemonRepository;

    public List<Pokemon> getAll(){
        return pokemonRepository.getAll();
    }

    //Busqueda con filtros

    public List<Pokemon> getByType(String tipo) {
        return pokemonRepository.getAll().stream().filter(
                pokemon -> pokemon.getTipo().contains(tipo)
        ).toList();
    }

    public List<Pokemon> getByWeakness(String tipo) {
        return pokemonRepository.getAll().stream().filter(
                pokemon -> pokemon.getDebilidades().contains(tipo)
        ).toList();
    }

    public List<Pokemon> getByUbication(String ubicacion) {
        return pokemonRepository.getAll().stream().filter(
                pokemon -> pokemon.getUbicaciones().contains(ubicacion)
        ).toList();
    }

    public List<Pokemon> getByRegion(String region) {
        return pokemonRepository.getAll().stream().filter(
                pokemon -> pokemon.getRegiones().contains(region)
        ).toList();
    }
}
