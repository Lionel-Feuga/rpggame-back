package com.rpg.rpggame.model;

public class Dice {
    
    protected int amount;

    public Dice(int newAmount) {
        this.amount = newAmount;
    }

    public long diceRoll() {
        double random = Math.random()*this.amount;
        return Math.round(random);
    }
}
