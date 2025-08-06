package com.rpg.rpggame.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BattleResult {
    private int playerHpLeft;
    private int enemyHpLeft;

    private int playerDamageTaken;
    private boolean playerDodged;
    private boolean enemyDodged;

    private int enemyDamageTaken;
    private boolean playerCrit;
    private boolean enemyCrit;

    private int enemyShieldCount = 0;
}
