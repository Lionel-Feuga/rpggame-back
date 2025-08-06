package com.rpg.rpggame.controller;

import com.rpg.rpggame.model.Character;
import com.rpg.rpggame.util.GameData;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/enemies")
@CrossOrigin(origins = "http://localhost:3000")
public class EnemyController {

    @GetMapping
    public List<Character> getAllEnemies() {
        return GameData.enemyList;
    }

   @GetMapping("/{id}")
    public Character getOneEnemy(@PathVariable long id) {
        return GameData.getEnemyById(id);

}
}