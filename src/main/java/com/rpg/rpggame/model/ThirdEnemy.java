package com.rpg.rpggame.model;

public class ThirdEnemy extends Archer {
    
    public ThirdEnemy() {
        super("Gobelin Guerrier");
        this.strength = 12;
        this.agility = 8;
        this.intelligence = 2;
        this.defense = 5;
        this.maxHp = 70;
        this.currentHp = this.maxHp;
    }
}
