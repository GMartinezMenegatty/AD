
package org.example.service;

import org.example.model.Pokemon;
import org.example.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonService {

    @Autowired
    private PokemonRepository pokemonRepository;

    @Autowired
    public PokemonService(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    public Pokemon upsert(Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    public List<Pokemon> list() {
        return pokemonRepository.findAll();
    }

    public Optional<Pokemon> getById(String id) {
        return pokemonRepository.findById(id);
    }
}
