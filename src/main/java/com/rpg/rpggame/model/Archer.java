package com.rpg.rpggame.model;

public class Archer extends Character{
    
    public Archer(String name) {
        super(name);
        this.className = "archer";
        this.strength = 8;
        this.agility = 14;
        this.intelligence = 4;
        this.defense = 6;   
        this.maxHp = 100;
        this.currentHp = this.maxHp;
    }
}
