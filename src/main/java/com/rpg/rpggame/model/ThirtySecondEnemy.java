package com.rpg.rpggame.model;

public class ThirtySecondEnemy extends Character {
    
    public ThirtySecondEnemy() {
        super("Hyène malade affamée");
        this.strength = 15;
        this.agility = 30;
        this.intelligence = 15;
        this.defense = 15;
        this.maxHp = 180;
        this.currentHp = this.maxHp;
    }
}
