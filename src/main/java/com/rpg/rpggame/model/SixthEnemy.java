package com.rpg.rpggame.model;

public class SixthEnemy extends Character {
    
    public SixthEnemy() {
        super("Gobelin Archer");
        this.strength = 8;
        this.agility = 12;
        this.intelligence = 5;
        this.defense = 5;
        this.maxHp = 75;
        this.currentHp = this.maxHp;
    }
}
