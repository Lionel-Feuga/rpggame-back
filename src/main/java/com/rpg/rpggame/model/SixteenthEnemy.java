package com.rpg.rpggame.model;

public class SixteenthEnemy extends Character {
    
    public SixteenthEnemy() {
        super("Démon mineur");
        this.strength = 12;
        this.agility = 18;
        this.intelligence = 25;
        this.defense = 13;
        this.maxHp = 145;
        this.currentHp = this.maxHp;
    }
}
