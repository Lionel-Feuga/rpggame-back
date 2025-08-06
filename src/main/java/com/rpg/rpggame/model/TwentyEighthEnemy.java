package com.rpg.rpggame.model;

public class TwentyEighthEnemy extends Character {
    
    public TwentyEighthEnemy() {
        super("Fossoyeur fou");
        this.strength = 50;
        this.agility = 18;
        this.intelligence = 20;
        this.defense = 20; 
        this.maxHp = 190;
        this.currentHp = this.maxHp;
    }
}
