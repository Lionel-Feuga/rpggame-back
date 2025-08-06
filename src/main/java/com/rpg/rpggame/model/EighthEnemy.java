package com.rpg.rpggame.model;

import com.rpg.rpggame.dto.AttackReturn;

public class EighthEnemy extends Character {

    private int shieldCount = 0; 

    public EighthEnemy() {
        super("Gobelin Chaman");
        this.strength = 3;
        this.agility = 5;
        this.intelligence = 18;
        this.defense = 5;
        this.maxHp = 75;
        this.currentHp = this.maxHp;
    }

    @Override
    public String chooseAction() {
        double random = Math.random();
        if (random < 0.5) {
            return "attack";
        } else if (random < 0.75 && this.currentHp <= 40) {
            return "heal";
        } else {
            return "shield";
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
            case "heal":
                this.heal(40);
                return null;
            case "shield":
                this.defense += 3;
                this.shieldCount += 1; 
                return null;
            default:
                return null;
        }
    }

    public int getShieldCount() {
        return this.shieldCount;
    }
}
