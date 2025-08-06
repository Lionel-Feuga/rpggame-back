package com.rpg.rpggame.model;

public class EleventhEnemy extends Character{

    public EleventhEnemy() {
        super("Worg");
        this.strength = 24;
        this.agility = 15;
        this.intelligence = 5;
        this.defense = 8;
        this.maxHp = 140;
        this.currentHp = this.maxHp;
    }   
}
