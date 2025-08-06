package com.rpg.rpggame.model;

public class TwentyThirdEnemy extends Character {
    
    public TwentyThirdEnemy() {
        super("Cultiste");
        this.strength = 5;
        this.agility = 15;
        this.intelligence = 34;
        this.defense = 10;
        this.maxHp = 135;
        this.currentHp = this.maxHp;    
    }
}
