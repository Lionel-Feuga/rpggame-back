package com.rpg.rpggame.model;

public class TwentySixthEnemy extends Character {
    
    public TwentySixthEnemy() {
        super("Ombre rampante");
        this.strength = 15;
        this.agility = 45;
        this.intelligence = 50;
        this.defense = 5;
        this.maxHp = 180;
        this.currentHp = this.maxHp;
    }
}
