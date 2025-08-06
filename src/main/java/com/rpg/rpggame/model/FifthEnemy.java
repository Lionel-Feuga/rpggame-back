package com.rpg.rpggame.model;

public class FifthEnemy extends Character{
   
   public FifthEnemy() {
       super("Loup vétéran");
       this.strength = 14;
       this.agility = 10;
       this.intelligence = 3; 
       this.defense = 8;
       this.maxHp = 85;
       this.currentHp = this.maxHp;
    }

}
