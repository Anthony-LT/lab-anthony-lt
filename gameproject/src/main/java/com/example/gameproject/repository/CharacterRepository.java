package com.example.gameproject.repository;

import com.example.gameproject.model.Character;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CharacterRepository extends JpaRepository<Character, Long> {
    List<Character> findByRegionName(String regionName);
    Character findByName(String name);
}
