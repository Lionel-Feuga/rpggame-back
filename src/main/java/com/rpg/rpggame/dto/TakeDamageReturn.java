package com.rpg.rpggame.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TakeDamageReturn {
    private int currentHp;
    private boolean isDodged;
    private int damageTaken;
}
