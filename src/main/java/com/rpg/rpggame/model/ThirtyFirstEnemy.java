package com.rpg.rpggame.model;

public class ThirtyFirstEnemy extends Character {
    
    public ThirtyFirstEnemy() {
        super("Esprit de la forêt morte");
        this.strength = 22;
        this.agility = 12;
        this.intelligence = 41; 
        this.defense = 20;
        this.maxHp = 220;
        this.currentHp = this.maxHp;
    }
}
