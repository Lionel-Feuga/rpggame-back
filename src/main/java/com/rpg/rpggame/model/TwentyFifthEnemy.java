package com.rpg.rpggame.model;

public class TwentyFifthEnemy extends Character {
    
    public TwentyFifthEnemy() {
        super("Gargouille de pierre");
        this.strength = 45;
        this.agility = 15;
        this.intelligence = 15;
        this.defense = 28;
        this.maxHp = 210; 
        this.currentHp = this.maxHp;
    }
}
