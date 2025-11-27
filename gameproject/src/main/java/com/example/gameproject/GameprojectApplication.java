package com.example.gameproject;

import com.example.gameproject.ConsolePlayer.GameConsole;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GameprojectApplication {

    public static void main(String[] args) {
        SpringApplication.run(GameprojectApplication.class, args);

        GameConsole.startGame();
    }
}
