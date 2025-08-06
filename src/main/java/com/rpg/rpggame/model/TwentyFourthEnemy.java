package com.rpg.rpggame.model;

public class TwentyFourthEnemy extends Character {
    
    public TwentyFourthEnemy() {
        super("Arbre hanté");
        this.strength = 39;
        this.agility = 5;
        this.intelligence = 5; 
        this.defense = 20;
        this.maxHp = 190;
        this.currentHp = this.maxHp;
    }
}
