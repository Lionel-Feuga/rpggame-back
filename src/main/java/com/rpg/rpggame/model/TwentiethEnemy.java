package com.rpg.rpggame.model;

public class TwentiethEnemy extends Character {
    
    public TwentiethEnemy() {
        super("Scarabé mutant");
        this.strength = 22;
        this.agility = 28;
        this.intelligence = 10;
        this.defense = 20;
        this.maxHp = 170;
        this.currentHp = this.maxHp;
    }
}
