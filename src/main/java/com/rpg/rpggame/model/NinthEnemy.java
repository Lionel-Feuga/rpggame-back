package com.rpg.rpggame.model;

public class NinthEnemy extends Character {
 
    public NinthEnemy() {
        super("Ours sauvage");
        this.strength = 22;
        this.agility = 0;
        this.intelligence = 3;
        this.defense = 12;
        this.maxHp = 135;
        this.currentHp = this.maxHp;
    }
}
