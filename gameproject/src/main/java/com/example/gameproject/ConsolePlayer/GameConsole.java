package com.example.gameproject.ConsolePlayer;

import com.example.gameproject.model.Region;

import java.util.Random;
import java.util.Scanner;

public class GameConsole {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void startGame() {
        System.out.println("🎮 Bienvenue dans le jeu !");

        System.out.print("Entrez votre nom de joueur : ");
        String playerName = scanner.nextLine();

        System.out.println("👋 Bonjour, " + playerName + " !");
        System.out.println("------------------------------");
        while (true) {
            Region region = chooseRegion();

            if (region == null) {
                System.out.println("❌ Vous quittez le jeu. À bientôt !");
                break;
            }

            System.out.println("✅ Vous entrez dans la région : " + region.getName());
            exploreRegion(region);
        }
    }

    // Choix de région
    private static Region chooseRegion() {
        System.out.println("\nChoisissez une région :");
        System.out.println("1. Plaine");
        System.out.println("2. Forêt");
        System.out.println("3. Désert");
        System.out.println("4. Montagne");
        System.out.println("0. Quitter le jeu");
        System.out.print("👉 Votre choix : ");

        int choix = scanner.nextInt();
        scanner.nextLine(); // vider le buffer

        return switch (choix) {
            case 1 -> new Region("Plaine");
            case 2 -> new Region("Forêt");
            case 3 -> new Region("Désert");
            case 4 -> new Region("Montagne");
            case 0 -> null;
            default -> {
                System.out.println("❌ Choix invalide !");
                yield chooseRegion();
            }
        };
    }


    private static void exploreRegion(Region region) {
        int combats = 0;

        while (combats < 5) {
            System.out.println("\n➡️ Choisissez une direction (haut / bas / gauche / droite) : ");
            String direction = scanner.nextLine().trim().toLowerCase();

            if (!direction.matches("haut|bas|gauche|droite")) {
                System.out.println("⚠️ Direction invalide !");
                continue;
            }

            combats++;
            System.out.println("🚶 Vous allez vers le " + direction + " ...");


            String ennemi = getRandomEnemy(region);
            System.out.println("💥 Un ennemi apparaît : " + ennemi + " !");
            System.out.println("⚔️ Main en cours...");
            simulateBattle();

            System.out.println("🏆 Ennemi vaincu !");
        }


        String boss = getBoss(region);
        System.out.println("\n👑 Un BOSS apparaît : " + boss + " !");
        simulateBattle();
        System.out.println("🔥 Vous avez vaincu le boss " + boss + " !");
        System.out.println("🎉 Région " + region.getName() + " nettoyée !");
    }

    private static String getRandomEnemy(Region region) {
        String[] enemies = {"Gobelin", "Slime", "Loup", "Bandit", "Spectre"};
        return enemies[random.nextInt(enemies.length)];
    }

    private static String getBoss(Region region) {
        return switch (region.getName()) {
            case "Plaine" -> "Seigneur Minotaure";
            case "Forêt" -> "Ent Ancien";
            case "Désert" -> "Scorpion Géant";
            case "Montagne" -> "Dragon de Pierre";
            default -> "Boss Mystérieux";
        };
    }

    private static void simulateBattle() {
        try {
            Thread.sleep(1000); // pause pour effet dramatique
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
