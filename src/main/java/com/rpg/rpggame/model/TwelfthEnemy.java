package com.rpg.rpggame.model;

public class TwelfthEnemy extends Character {
    
    public TwelfthEnemy() {
        super("Orc novice");
        this.strength = 29;
        this.agility = 7;
        this.intelligence = 4;
        this.defense = 15;
        this.maxHp = 150;
        this.currentHp = this.maxHp;
    }
}
