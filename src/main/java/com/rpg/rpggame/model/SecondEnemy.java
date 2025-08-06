package com.rpg.rpggame.model;

public class SecondEnemy extends Mage {
    
    public SecondEnemy() {
        super("Gobelin Mage Apprenti");
        this.strength = 8;
        this.agility = 5;
        this.intelligence = 10;
        this.maxHp = 55;
        this.currentHp = this.maxHp;
    }
}
