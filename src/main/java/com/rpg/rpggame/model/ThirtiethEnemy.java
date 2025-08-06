package com.rpg.rpggame.model;

public class ThirtiethEnemy extends Character {
    
    public ThirtiethEnemy() {
        super("Élémentaire de boue");
        this.strength = 40;
        this.agility = 5;
        this.intelligence = 38;
        this.defense = 20;
        this.maxHp = 200; 
        this.currentHp = this.maxHp;
    }
}
