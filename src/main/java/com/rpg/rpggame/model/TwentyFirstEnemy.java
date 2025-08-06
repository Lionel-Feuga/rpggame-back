package com.rpg.rpggame.model;

public class TwentyFirstEnemy extends Character {
    
    public TwentyFirstEnemy() {
        super("Gueule des Ténèbres");
        this.strength = 7;
        this.agility = 30; 
        this.intelligence = 14;
        this.defense = 12;
        this.maxHp = 140;
        this.currentHp = this.maxHp;
    }
}
