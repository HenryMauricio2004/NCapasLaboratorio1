package com.example.ncapaslaboratorio1.repository;

import com.example.ncapaslaboratorio1.common.PokemonList;
import com.example.ncapaslaboratorio1.domain.entities.Pokemon;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PokemonRepository {
    private final PokemonList pokemonList;

    public List<Pokemon> getAll() {
        return pokemonList.getPokemons();
    }

}
