package com.rpg.rpggame.model;

public class FirstEnemy extends Warrior {
    
    public FirstEnemy() {
        super("Jeune Guerrier Gobelin");
        this.strength = 8;
        this.agility = 5;
        this.intelligence = 2;
        this.defense = 2;
        this.maxHp = 60;
        this.currentHp = this.maxHp;
    }
}
