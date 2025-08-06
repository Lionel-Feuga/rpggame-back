package com.rpg.rpggame.model;

import lombok.Getter;
import lombok.Setter;
import com.rpg.rpggame.dto.AttackReturn;
import com.rpg.rpggame.dto.TakeDamageReturn;

@Getter
@Setter
public abstract class Character {
    private static long idCounter = 1;
    
    protected long id;
    protected String name, className;
    protected int level, maxHp, currentHp;
    protected int attack, defense, strength, agility, intelligence, armorClass;

    public Character(String name) {
        this.id = idCounter++;
        this.name = name;
        this.className = "";
        this.level = 1;
        this.maxHp = 100;
        this.currentHp = maxHp;
        this.armorClass = 0;
        this.defense = 0;
        this.attack = 0;
        this.strength = 0;
        this.agility = 0;
        this.intelligence = 0;
    }

    public AttackReturn calculateAttack() {
        DiceOf21 diceOf21 = new DiceOf21();
        long doesPlayerHit = diceOf21.diceRoll();
        int baseStat = Math.max(strength, Math.max(intelligence, agility));
        int baseAttack = baseStat * 2;

        boolean isItCritical = Math.random() * 100 < agility;
        int finalAttack = isItCritical ? baseAttack * 2 : baseAttack;

        AttackReturn result = new AttackReturn();
        result.setAttack(finalAttack);
        result.setCritical(isItCritical);

    return result;
    }


    public void heal(int amount) {
        this.currentHp = Math.min(this.maxHp, this.currentHp + amount);
    }

    public TakeDamageReturn takeDamage(AttackReturn attackDto) {
      boolean isItDodged = Math.random() * 100 < agility;
      int damageTaken = 0;

      if (!isItDodged) {
          damageTaken = Math.max(0, attackDto.getAttack() - this.defense);
          this.currentHp = Math.max(0, this.currentHp - damageTaken);
      }

      TakeDamageReturn result = new TakeDamageReturn();
      result.setCurrentHp(this.currentHp);
      result.setDodged(isItDodged);
      result.setDamageTaken(damageTaken);

    return result;
    }   

    public String chooseAction() {
        return "attack";
    }
}