package com.example.ncapaslaboratorio1;

import com.example.ncapaslaboratorio1.components.PokemonController;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Scanner;

@SpringBootApplication
public class NCapasLaboratorio1Application {

    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        SpringApplication.run(NCapasLaboratorio1Application.class, args);
    }

    @Bean
    public CommandLineRunner run(PokemonController pokemonController) {

        return args -> {
            while (true){
                System.out.println("================================================================");
                System.out.println("BIENVENIDO A LA POKEDEX");
                System.out.println("Ingrese el tipo de busqueda\n" +
                        "1) Todos los Pokemon\n" +
                        "2) Buscar por Tipo\n" +
                        "3) Buscar por Debilidad de tipo\n" +
                        "4) Buscar por Ubicacion comun\n" +
                        "presione cualquier otro numero para salir\n");
                int seleccion = scanner.nextInt();

                switch (seleccion){
                    case 1:
                        pokemonController.getAllPokemons();
                        continue;
                    case 2:
                        pokemonController.getPokemonsByType();
                        continue;
                    case 3:
                        pokemonController.getPokemonsByWeakness();
                        continue;
                    case 4:
                        pokemonController.getPokemonsByUbication();
                        continue;
                    default:
                        break;
                }

                return;
            }

        };
    }
}
