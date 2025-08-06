package com.rpg.rpggame.model;

public class Mage extends Character {
    
    public Mage(String name) {
        super(name);
        this.className = "mage";
        this.strength = 3;
        this.agility = 6;
        this.intelligence = 15;
        this.defense = 5;
        this.maxHp = 90;
        this.currentHp = this.maxHp;
    }

}
