package com.rpg.rpggame.model;

public class FourthEnemy extends Character {
    
    public FourthEnemy() {
        super("Loup des montagnes");
        this.strength = 12;
        this.agility = 10;
        this.intelligence = 1;
        this.defense = 7;
        this.maxHp = 70;
        this.currentHp = this.maxHp;
    }
}
