package com.rpg.rpggame.model;

public class SeventhEnemy extends Character {
    
    public SeventhEnemy() {
        super("Bandit solitaire");
        this.strength = 14;
        this.agility = 15; 
        this.intelligence = 8;
        this.defense = 8;
        this.maxHp = 90;
        this.currentHp = this.maxHp;
    }
}
