package com.rpg.rpggame.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AttackRequest {
    private int playerId;
    private int enemyId;
    private String action;
}
