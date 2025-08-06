package com.rpg.rpggame.model;

import com.rpg.rpggame.dto.AttackReturn;

public class ThirteenthEnemy extends Character {
    
    private int agilityBuffCount = 0;

    public ThirteenthEnemy() {
        super("Gobelin général");
        this.strength = 12;
        this.agility = 20;
        this.intelligence = 8;
        this.defense = 10;
        this.maxHp = 120;
        this.currentHp = this.maxHp;
    }

    @Override
    public String chooseAction() {
        double random = Math.random();
        if (random < 0.5) {
            return "attack";
        } else if (random < 0.75) {
            return "agilityBuff";
        } else {
            return "block";
        }
    }

    public AttackReturn performAction(String action, Character target) {
        switch (action) {
            case "attack":
                AttackReturn attack = this.calculateAttack();
                if (target != null) {
                    target.takeDamage(attack);
                }
                return attack;
            case "agilityBuff":
                this.agility += 5;
                this.agilityBuffCount += 1;
                return null;
            case "block": 
                this.heal(40);    
                return null;
            default:    
                return null;
        }
    }

    public int getagilityBuffCount() {
        return this.agilityBuffCount;
    }

}
