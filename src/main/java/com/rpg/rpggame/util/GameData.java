package com.rpg.rpggame.util;

import com.rpg.rpggame.model.*;
import com.rpg.rpggame.model.Character;
import java.util.*;

public class GameData {
    public static final List<Character> enemyList = new ArrayList<>();
    public static final List<Character> playerList = new ArrayList<>();
    private static long nextPlayerId = 1000;

    static {
        enemyList.add(new FirstEnemy());
        enemyList.add(new SecondEnemy());
        enemyList.add(new ThirdEnemy());
        enemyList.add(new FourthEnemy());
        enemyList.add(new FifthEnemy());
        enemyList.add(new SixthEnemy());
        enemyList.add(new SeventhEnemy());
        enemyList.add(new EighthEnemy());
        enemyList.add(new NinthEnemy());
        enemyList.add(new TenthEnemy());
        enemyList.add(new EleventhEnemy());
        enemyList.add(new TwelfthEnemy());
        enemyList.add(new ThirteenthEnemy());
        enemyList.add(new FourteenthEnemy());
        enemyList.add(new FifthteenthEnemy());
        enemyList.add(new SixteenthEnemy());
        enemyList.add(new SeventeenthEnemy());
        enemyList.add(new EighteenthEnemy());
        enemyList.add(new NineteenthEnemy());
        enemyList.add(new TwentiethEnemy());
        enemyList.add(new TwentyFirstEnemy());
        enemyList.add(new TwentySecondEnemy());
        enemyList.add(new TwentyThirdEnemy());
        enemyList.add(new TwentyFourthEnemy());
        enemyList.add(new TwentyFifthEnemy());
        enemyList.add(new TwentySixthEnemy());
        enemyList.add(new TwentyEighthEnemy());
        enemyList.add(new TwentyNinthEnemy());
        enemyList.add(new ThirtiethEnemy());
        enemyList.add(new ThirtyFirstEnemy());
        enemyList.add(new ThirtySecondEnemy());
    }

    public static long getNextPlayerId() {
        return nextPlayerId++;
    }

    public static Character getEnemyById(long id) {
        return enemyList.stream()
            .filter(e -> e.getId() == id)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Aucun ennemi trouvé avec l’ID : " + id));
    }

    public static Character getPlayerById(long id) {
        return playerList.stream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Aucun personnage trouvé avec l’ID : " + id));
    }
}
