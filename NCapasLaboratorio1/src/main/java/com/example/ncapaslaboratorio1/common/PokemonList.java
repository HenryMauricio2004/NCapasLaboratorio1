package com.example.ncapaslaboratorio1.common;

import com.example.ncapaslaboratorio1.domain.entities.Pokemon;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PokemonList {

    private final List<Pokemon> pokemonList;

    public PokemonList(){

        this.pokemonList = new ArrayList<>();

        this.pokemonList.add(Pokemon.builder()
                .id(1)
                .nombre("Bulbasaur")
                .tipo(List.of("Planta", "Veneno"))
                .debilidades(List.of("Fuego", "Psíquico", "Volador", "Hielo"))
                .ubicaciones(List.of("Bosque", "Hierba Alta"))
                .regiones(List.of("Kanto"))
                .build());

        this.pokemonList.add(Pokemon.builder()
                .id(4)
                .nombre("Charmander")
                .tipo(List.of("Fuego"))
                .debilidades(List.of("Agua", "Roca", "Tierra"))
                .ubicaciones(List.of("Montaña", "Hierba Alta"))
                .regiones(List.of("Kanto"))
                .build());

        this.pokemonList.add(Pokemon.builder()
                .id(7)
                .nombre("Squirtle")
                .tipo(List.of("Agua"))
                .debilidades(List.of("Eléctrico", "Planta"))
                .ubicaciones(List.of("Lago", "Río"))
                .regiones(List.of("Kanto"))
                .build());

        this.pokemonList.add(Pokemon.builder()
                .id(25)
                .nombre("Pikachu")
                .tipo(List.of("Eléctrico"))
                .debilidades(List.of("Tierra"))
                .ubicaciones(List.of("Bosque", "Hierba Alta"))
                .regiones(List.of("Kanto", "Johto"))
                .build());

        this.pokemonList.add(Pokemon.builder()
                .id(39)
                .nombre("Jigglypuff")
                .tipo(List.of("Normal", "Hada"))
                .debilidades(List.of("Acero", "Veneno"))
                .ubicaciones(List.of("Hierba Alta", "Pradera"))
                .regiones(List.of("Kanto", "Johto"))
                .build());

        this.pokemonList.add(Pokemon.builder()
                .id(52)
                .nombre("Meowth")
                .tipo(List.of("Normal"))
                .debilidades(List.of("Lucha"))
                .ubicaciones(List.of("Ciudad", "Pradera"))
                .regiones(List.of("Kanto", "Alola"))
                .build());

        this.pokemonList.add(Pokemon.builder()
                .id(74)
                .nombre("Geodude")
                .tipo(List.of("Roca", "Tierra"))
                .debilidades(List.of("Agua", "Planta", "Lucha", "Tierra", "Acero"))
                .ubicaciones(List.of("Cueva", "Montaña"))
                .regiones(List.of("Kanto", "Johto", "Hoenn"))
                .build());

        this.pokemonList.add(Pokemon.builder()
                .id(94)
                .nombre("Gengar")
                .tipo(List.of("Fantasma", "Veneno"))
                .debilidades(List.of("Fantasma", "Siniestro", "Psíquico"))
                .ubicaciones(List.of("Cueva", "Bosque"))
                .regiones(List.of("Kanto"))
                .build());

        this.pokemonList.add(Pokemon.builder()
                .id(133)
                .nombre("Eevee")
                .tipo(List.of("Normal"))
                .debilidades(List.of("Lucha"))
                .ubicaciones(List.of("Pradera", "Bosque"))
                .regiones(List.of("Kanto", "Johto", "Sinnoh"))
                .build());

        this.pokemonList.add(Pokemon.builder()
                .id(150)
                .nombre("Mewtwo")
                .tipo(List.of("Psíquico"))
                .debilidades(List.of("Siniestro", "Fantasma", "Bicho"))
                .ubicaciones(List.of("Cueva"))
                .regiones(List.of("Kanto"))
                .build());

    }

    public List<Pokemon> getPokemons() {
        return pokemonList;
    }

}
