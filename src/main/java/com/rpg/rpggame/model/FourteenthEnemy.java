package com.rpg.rpggame.model;

public class FourteenthEnemy extends Character {
    
    public FourteenthEnemy() {
        super("Serpent géant");
        this.strength = 24;
        this.agility = 12;
        this.intelligence = 10;
        this.defense = 18;
        this.maxHp = 165;
        this.currentHp = this.maxHp;
    }
}
