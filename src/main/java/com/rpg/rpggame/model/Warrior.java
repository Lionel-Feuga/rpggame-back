package com.rpg.rpggame.model;

public class Warrior extends Character {

    public Warrior(String name) {
        super(name);
        this.className = "warrior";
        this.strength = 12;
        this.agility = 4;
        this.intelligence = 2;
        this.defense = 10;
        this.maxHp = 120; 
        this.currentHp = this.maxHp;
    }

}
