package com.pokemon.pokedex.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.pokemon.pokedex.dto.PokemonResponse;

@Service
public class PokemonService {

	@Cacheable(value = "pokemon", key = "#name")
	public PokemonResponse getPokemon(String name) {

	    try {

	        String url =
	                "https://pokeapi.co/api/v2/pokemon/" + name;

	        RestTemplate restTemplate =
	                new RestTemplate();

	        JsonNode response =
	                restTemplate.getForObject(url, JsonNode.class);

	        PokemonResponse pokemon =
	                new PokemonResponse();

	        pokemon.setName(
	                response.get("name").asText());

	        pokemon.setHeight(
	                response.get("height").asInt());

	        pokemon.setWeight(
	                response.get("weight").asInt());

	        String image =
	                response.get("sprites")
	                        .get("front_default")
	                        .asText();

	        pokemon.setImage(image);

	        return pokemon;

	    } catch (Exception e) {

	        return null;
	    }
	}
}