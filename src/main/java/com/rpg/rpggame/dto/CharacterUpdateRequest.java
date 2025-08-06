package com.rpg.rpggame.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CharacterUpdateRequest {
    private int level;
    private int maxHp;
    private int currentHp;
    private int defense;
    private int strength;
    private int agility;
    private int intelligence;
}
