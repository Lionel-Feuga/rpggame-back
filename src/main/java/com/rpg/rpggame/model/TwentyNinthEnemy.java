package com.rpg.rpggame.model;

public class TwentyNinthEnemy extends Character {
    
    public TwentyNinthEnemy() {
        super("Chauve-souris vampirique");
        this.strength = 34;
        this.agility = 25;
        this.intelligence = 10;
        this.defense = 15;
        this.maxHp = 170;
        this.currentHp = this.maxHp;
    }
}
