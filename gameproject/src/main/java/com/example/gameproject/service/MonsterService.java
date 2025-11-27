package com.example.gameproject.service;

import com.example.gameproject.model.Monster;
import com.example.gameproject.repository.MonsterRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MonsterService {

    private final MonsterRepository monsterRepository;

    public MonsterService(MonsterRepository monsterRepository) {
        this.monsterRepository = monsterRepository;
    }

    public List<Monster> getAllMonsters() {
        return monsterRepository.findAll();
    }

    public Optional<Monster> getMonsterById(Long id) {
        return monsterRepository.findById(id);
    }

    public Monster addMonster(Monster monster) {
        return monsterRepository.save(monster);
    }

    public Monster updateMonster(Long id, Monster updatedMonster) {
        return monsterRepository.findById(id).map(existing -> {
            existing.setName(updatedMonster.getName());
            existing.setLevel(updatedMonster.getLevel());
            existing.setHp(updatedMonster.getHp());
            existing.setAttack(updatedMonster.getAttack());
            existing.setDefense(updatedMonster.getDefense());
            existing.setRegion(updatedMonster.getRegion());
            return monsterRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Monster not found"));
    }


    public void deleteMonster(Long id) {
        monsterRepository.deleteById(id);
    }
}