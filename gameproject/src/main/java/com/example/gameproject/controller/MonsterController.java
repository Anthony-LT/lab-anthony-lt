package com.example.gameproject.controller;

import com.example.gameproject.model.Monster;
import com.example.gameproject.service.MonsterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/monsters")
public class MonsterController {

    private final MonsterService monsterService;

    public MonsterController(MonsterService monsterService) {
        this.monsterService = monsterService;
    }

    @GetMapping
    public List<Monster> getAllMonsters() {
        return monsterService.getAllMonsters();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Monster> getMonsterById(@PathVariable Long id) {
        return monsterService.getMonsterById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Monster createMonster(@RequestBody Monster monster) {
        return monsterService.addMonster(monster);
    }

    @PutMapping("/{id}")
    public Monster updateMonster(@PathVariable Long id, @RequestBody Monster updatedMonster) {
        return monsterService.updateMonster(id, updatedMonster);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMonster(@PathVariable Long id) {
        monsterService.deleteMonster(id);
        return ResponseEntity.noContent().build();
    }
}
