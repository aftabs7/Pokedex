package com.pokemon.pokedex.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pokemon.pokedex.dto.PokemonResponse;
import com.pokemon.pokedex.service.PokemonService;

@RestController
@RequestMapping("/api/pokemon")

@CrossOrigin(origins = "*")

public class PokemonController {

    @Autowired
    private PokemonService service;

    @GetMapping("/{name}")
    public PokemonResponse getPokemon(
            @PathVariable String name) {

        return service.getPokemon(name);
    }
}