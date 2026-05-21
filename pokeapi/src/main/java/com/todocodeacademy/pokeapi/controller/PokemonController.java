package com.todocodeacademy.pokeapi.controller;

import com.todocodeacademy.pokeapi.repository.PokeAPIClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PokemonController {
    @Autowired
    private PokeAPIClient pokeAPIClient;

    @GetMapping("/pokemon/{pokemonId}")
    public ResponseEntity<?> getPokemonInfo(@PathVariable("pokemonId") int pokemonId){
        return ResponseEntity.ok(pokeAPIClient.getPokemonInfo(pokemonId));
    }
}
