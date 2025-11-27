package com.example.gameproject.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;  // ex: "forest", "sand", "hill", "jungle"
    private String description;

    @OneToMany(mappedBy = "region", cascade = CascadeType.ALL)
    private List<Character> characters;

    @OneToMany(mappedBy = "region", cascade = CascadeType.ALL)
    private List<Monster> monsters;

    public Region(String name) {
        this.name = name;
    }

    public Region() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Character> getCharacters() {
        return characters;
    }

    public void setCharacters(List<Character> characters) {
        this.characters = characters;
    }

    public List<Monster> getMonsters() {
        return monsters;
    }

    public void setMonsters(List<Monster> monsters) {
        this.monsters = monsters;
    }
}
