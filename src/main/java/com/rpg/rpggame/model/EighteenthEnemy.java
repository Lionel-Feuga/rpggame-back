package com.rpg.rpggame.model;

public class EighteenthEnemy extends Character {
    
    public EighteenthEnemy() {
        super("Corbeau damnée");
        this.strength = 30;
        this.agility = 25;
        this.intelligence = 10;
        this.defense = 12;
        this.maxHp = 140;
        this.currentHp = this.maxHp;
    }
}
