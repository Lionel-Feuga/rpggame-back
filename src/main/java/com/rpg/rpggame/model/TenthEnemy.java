package com.rpg.rpggame.model;

public class TenthEnemy extends Character{
    
    public TenthEnemy() {
        super("Mercenaire");
        this.strength = 20;
        this.agility = 12;
        this.intelligence = 8;
        this.defense = 10;
        this.maxHp = 120;
        this.currentHp = this.maxHp;
    }
}
