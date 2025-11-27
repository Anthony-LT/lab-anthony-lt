package com.example.gameproject.service;

import com.example.gameproject.model.Character;
import org.springframework.stereotype.Service;

@Service

public class CombatService {

    public String startCombat(Character player, Character enemy) {
        StringBuilder combatLog = new StringBuilder();
        combatLog.append("Combat : ").append(player.getName())
                .append(" VS ").append(enemy.getName()).append("\n");

        while (player.getCurrentHp() > 0 && enemy.getCurrentHp() > 0) {

            // Tour du joueur
            combatLog.append(attack(player, enemy));

            if (enemy.getCurrentHp() <= 0) {
                combatLog.append(player.getName()).append(" a gagné !\n");
                break;
            }

            // Tour de l'ennemi
            combatLog.append(attack(enemy, player));

            if (player.getCurrentHp() <= 0) {
                combatLog.append(enemy.getName()).append(" a gagné !\n");
                break;
            }
        }

        return combatLog.toString();
    }

    private String attack(Character attacker, Character target) {
        int damage = attacker.getStrength() - target.getDefense();
        damage = Math.max(damage, 0);
        target.setCurrentHp(target.getCurrentHp() - damage);

        return attacker.getName() + " inflige " + damage + " dégâts à " +
                target.getName() + ". HP restant : " +
                target.getCurrentHp() + "/" + target.getMaxHp() + "\n";
    }
}

