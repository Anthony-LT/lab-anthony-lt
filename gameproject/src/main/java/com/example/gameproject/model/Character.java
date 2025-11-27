package com.example.gameproject.model;

import jakarta.persistence.*;

@Entity
@Table(name = "characters")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int level;
    private int strength;
    private int agility;
    private int magic;
    private int maxHp;
    private int currentHp;
    private int defense;

    public int getMaxHp() { return maxHp; }
    public void setMaxHp(int maxHp) { this.maxHp = maxHp; }

    public int getCurrentHp() { return currentHp; }
    public void setCurrentHp(int currentHp) { this.currentHp = currentHp; }

    public int getDefense() { return defense; }
    public void setDefense(int defense) { this.defense = defense; }



    @ManyToOne
    @JoinColumn(name = "region_id")
    private Region region;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public int getAgility() { return agility; }
    public void setAgility(int agility) { this.agility = agility; }

    public int getMagic() { return magic; }
    public void setMagic(int magic) { this.magic = magic; }

    public Region getRegion() { return region; }
    public void setRegion(Region region) { this.region = region; }
}
