package com.example.ncapaslaboratorio1.components;

import com.example.ncapaslaboratorio1.domain.entities.Pokemon;
import com.example.ncapaslaboratorio1.services.PokemonServices;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class PokemonController {

    private final PokemonServices pokemonServices;
    private Scanner scanner = new Scanner(System.in);

    public PokemonController(PokemonServices pokemonServices) {
        this.pokemonServices = pokemonServices;
    }

    public void getAllPokemons(){
        printPokemonList(pokemonServices.getAll());
    }

    public void getPokemonsByType(){
        System.out.println("Ingrese el tipo:");
        String tipo = scanner.nextLine();

        printPokemonList(pokemonServices.getByType(tipo));
    }

    public void getPokemonsByWeakness(){
        System.out.println("Ingrese el tipo de debilidad:");
        String tipo = scanner.nextLine();

        printPokemonList(pokemonServices.getByWeakness(tipo));
    }

    public void getPokemonsByUbication(){
        System.out.println("Ingrese la ubicación del pokemon:");
        String ubicacion = scanner.nextLine();

        printPokemonList(pokemonServices.getByUbication(ubicacion));
    }

    private void printPokemonList(List<Pokemon> lista){
        lista.forEach(
                pokemon -> {
                    System.out.println(
                            "[PKM] Nombre: " + pokemon.getNombre() +
                                    " | Tipo: " + pokemon.getTipo() +
                                    " | Debilidades: " + pokemon.getDebilidades()
                            );
                }
        );

    }
}
