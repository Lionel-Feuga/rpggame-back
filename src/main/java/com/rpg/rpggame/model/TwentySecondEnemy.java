package com.rpg.rpggame.model;

public class TwentySecondEnemy extends Character {
    
    public TwentySecondEnemy() {
        super("Mante Faucheuse");
        this.strength = 32;
        this.agility = 22;
        this.intelligence = 10;
        this.defense = 15;
        this.maxHp = 150;
        this.currentHp = this.maxHp;
    }
}
