package com.rpg.rpggame.model;

public class SeventeenthEnemy extends Character {
    
    public SeventeenthEnemy() {
        super("Squelette armé");
        this.strength = 32;
        this.agility = 12;
        this.intelligence = 10;
        this.defense = 18;
        this.maxHp = 155;
        this.currentHp = this.maxHp;
    }
}
