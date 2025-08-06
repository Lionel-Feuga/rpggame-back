package com.rpg.rpggame.controller;

import com.rpg.rpggame.dto.BattleResult;
import com.rpg.rpggame.dto.AttackRequest;
import com.rpg.rpggame.dto.AttackReturn;
import com.rpg.rpggame.dto.TakeDamageReturn;
import com.rpg.rpggame.model.Character;
import com.rpg.rpggame.model.EighthEnemy;
import com.rpg.rpggame.util.GameData;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fight")
@CrossOrigin("http://localhost:3000")
public class FightController {

    @PostMapping
    public BattleResult attack(@RequestBody AttackRequest request) {
        int playerId = request.getPlayerId();
        int enemyId = request.getEnemyId();
        String action = request.getAction();

        Character player = GameData.getPlayerById(playerId);
        Character enemy = GameData.getEnemyById(enemyId);

        BattleResult result = new BattleResult();

        if (action.equals("attack")) {
            AttackReturn playerAttack = player.calculateAttack();
            TakeDamageReturn enemyDamageResult = enemy.takeDamage(playerAttack);

            result.setEnemyHpLeft(enemy.getCurrentHp());
            result.setEnemyDamageTaken(playerAttack.getAttack());
            result.setEnemyDodged(enemyDamageResult.isDodged());
            result.setPlayerCrit(playerAttack.isCritical());
            result.setEnemyCrit(false);

            if (enemy.getCurrentHp() > 0) {
                if (enemy instanceof EighthEnemy) {
                    EighthEnemy specialEnemy = (EighthEnemy) enemy;
                    String enemyAction = specialEnemy.chooseAction();

                    if (enemyAction.equals("attack")) {
                        AttackReturn enemyAttack = specialEnemy.performAction("attack", player);
                        TakeDamageReturn playerDamageResult = player.takeDamage(enemyAttack);

                        result.setPlayerHpLeft(player.getCurrentHp());
                        result.setPlayerDamageTaken(enemyAttack.getAttack());
                        result.setPlayerDodged(playerDamageResult.isDodged());
                        result.setEnemyCrit(enemyAttack.isCritical());
                    } else if (enemyAction.equals("heal")) {
                        specialEnemy.performAction("heal", null);
                        result.setPlayerHpLeft(player.getCurrentHp());
                        result.setPlayerDamageTaken(0);
                        result.setPlayerDodged(false);
                    } else if (enemyAction.equals("shield")) {
                        specialEnemy.performAction("shield", null);
                        result.setPlayerHpLeft(player.getCurrentHp());
                        result.setPlayerDamageTaken(0);
                        result.setPlayerDodged(false);
                        result.setEnemyShieldCount(specialEnemy.getShieldCount());
                    }
                } else {
                    AttackReturn enemyAttack = enemy.calculateAttack();
                    TakeDamageReturn playerDamageResult = player.takeDamage(enemyAttack);

                    result.setPlayerHpLeft(player.getCurrentHp());
                    result.setPlayerDamageTaken(enemyAttack.getAttack());
                    result.setPlayerDodged(playerDamageResult.isDodged());
                    result.setEnemyCrit(enemyAttack.isCritical());
                }
            } else {
                result.setPlayerHpLeft(player.getCurrentHp());
                result.setPlayerDamageTaken(0);
                result.setPlayerDodged(false);
            }

        } else if (action.equals("heal")) {
            player.heal(100);

            if (enemy instanceof EighthEnemy) {
                if (enemy.getCurrentHp() > 0) {
                    EighthEnemy specialEnemy = (EighthEnemy) enemy;
                    String enemyAction = specialEnemy.chooseAction();

                    if (enemyAction.equals("attack")) {
                        AttackReturn enemyAttack = specialEnemy.performAction("attack", player);
                        TakeDamageReturn playerDamageResult = player.takeDamage(enemyAttack);

                        result.setPlayerHpLeft(player.getCurrentHp());
                        result.setPlayerDamageTaken(enemyAttack.getAttack());
                        result.setPlayerDodged(playerDamageResult.isDodged());
                        result.setEnemyCrit(enemyAttack.isCritical());
                    } else if (enemyAction.equals("heal")) {
                        specialEnemy.performAction("heal", null);
                        result.setPlayerHpLeft(player.getCurrentHp());
                        result.setPlayerDamageTaken(0);
                        result.setPlayerDodged(false);
                    } else if (enemyAction.equals("shield")) {
                        specialEnemy.performAction("shield", null);
                        result.setPlayerHpLeft(player.getCurrentHp());
                        result.setPlayerDamageTaken(0);
                        result.setPlayerDodged(false);
                        result.setEnemyShieldCount(specialEnemy.getShieldCount());
                    }
                } else {
                    result.setPlayerHpLeft(player.getCurrentHp());
                    result.setPlayerDamageTaken(0);
                    result.setPlayerDodged(false);
                }

                result.setEnemyHpLeft(enemy.getCurrentHp());
                result.setEnemyDamageTaken(0);
                result.setEnemyDodged(false);
                result.setPlayerCrit(false);

            } else {
                if (enemy.getCurrentHp() > 0) {
                    AttackReturn enemyAttack = enemy.calculateAttack();
                    TakeDamageReturn playerDamageResult = player.takeDamage(enemyAttack);

                    result.setPlayerHpLeft(player.getCurrentHp());
                    result.setPlayerDamageTaken(enemyAttack.getAttack());
                    result.setPlayerDodged(playerDamageResult.isDodged());
                    result.setEnemyCrit(enemyAttack.isCritical());
                } else {
                    result.setPlayerHpLeft(player.getCurrentHp());
                    result.setPlayerDamageTaken(0);
                    result.setPlayerDodged(false);
                    result.setEnemyCrit(false);
                }

                result.setEnemyHpLeft(enemy.getCurrentHp());
                result.setEnemyDamageTaken(0);
                result.setEnemyDodged(false);
                result.setPlayerCrit(false);
            }
        }

        return result;
    }
}