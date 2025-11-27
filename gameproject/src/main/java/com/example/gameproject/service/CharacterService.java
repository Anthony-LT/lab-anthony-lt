package com.example.gameproject.service;

import com.example.gameproject.model.Character;
import com.example.gameproject.repository.CharacterRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CharacterService {

    private final CharacterRepository characterRepository;

    public CharacterService(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public List<Character> getAllCharacters() {
        return characterRepository.findAll();
    }

    public Optional<Character> getCharacterById(Long id) {
        return characterRepository.findById(id);
    }

    public Character addCharacter(Character character) {
        return characterRepository.save(character);
    }

    public Character updateCharacter(Long id, Character updatedCharacter) {
        return characterRepository.findById(id).map(existing -> {
            existing.setName(updatedCharacter.getName());
            existing.setLevel(updatedCharacter.getLevel());
            existing.setRegion(updatedCharacter.getRegion());
            return characterRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Character not found"));
    }

    public void deleteCharacter(Long id) {
        characterRepository.deleteById(id);
    }
}