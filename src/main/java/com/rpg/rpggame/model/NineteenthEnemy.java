package com.rpg.rpggame.model;

public class NineteenthEnemy extends Character {
    
    public NineteenthEnemy() {
        super("Chien de guerre possédé");
        this.strength = 35;
        this.agility = 18;
        this.intelligence = 8;
        this.defense = 15;
        this.maxHp = 150;
        this.currentHp = this.maxHp;
    }
}
