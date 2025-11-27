package com.example.gameproject.controller;

import com.example.gameproject.repository.CharacterRepository;
import com.example.gameproject.service.CombatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.gameproject.model.Character;

@RestController
@RequestMapping("/combat")
public class CombatController {

    private final CharacterRepository characterRepository;
    private final CombatService combatService;

    public CombatController(CharacterRepository characterRepository, CombatService combatService) {
        this.characterRepository = characterRepository;
        this.combatService = combatService;
    }

    @GetMapping("/start")
    public String startCombat(@RequestParam Long playerId, @RequestParam Long enemyId) {
        Character player = characterRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Joueur non trouvé"));

        Character enemy = characterRepository.findById(enemyId)
                .orElseThrow(() -> new RuntimeException("Ennemi non trouvé"));


        combatService.startCombat(player, enemy);

        return "Combat terminé entre " + player.getName() + " et " + enemy.getName();
    }
}
