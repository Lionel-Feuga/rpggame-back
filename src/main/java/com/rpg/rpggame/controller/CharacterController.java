package com.rpg.rpggame.controller;

import com.rpg.rpggame.dto.CharacterCreationRequest;
import com.rpg.rpggame.dto.CharacterUpdateRequest;
import com.rpg.rpggame.model.Character;
import com.rpg.rpggame.model.Warrior;
import com.rpg.rpggame.util.GameData;
import com.rpg.rpggame.model.Archer;
import com.rpg.rpggame.model.Mage;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/characters")
@CrossOrigin(origins = "http://localhost:3000")
public class CharacterController {
    
   @PostMapping
    public Character createCharacter(@RequestBody CharacterCreationRequest request) {
        String name = request.getName();
        String className = request.getClassName().toLowerCase();

        Character newCharacter;
        switch (className) {
            case "warrior":
                newCharacter = new Warrior(name);
                break;
            case "archer":
                newCharacter = new Archer(name);
                break;
            case "mage":
                newCharacter = new Mage(name);
                break;
            default:
                throw new IllegalArgumentException("Classe inconnue : " + className);
        }

        newCharacter.setId(GameData.getNextPlayerId());
        GameData.playerList.add(newCharacter);
        return newCharacter;
    }

    @GetMapping
    public List<Character> getAllCharacters() {
        return GameData.playerList;
    }
    
    @PutMapping("/{id}")
    public Character modifyStats(@PathVariable long id, @RequestBody CharacterUpdateRequest player) {
        Character inGamePlayer = GameData.getPlayerById(id);
        inGamePlayer.setLevel(player.getLevel() + 1);
        inGamePlayer.setMaxHp(player.getMaxHp());
        inGamePlayer.setCurrentHp(player.getCurrentHp());
        inGamePlayer.setDefense(player.getDefense());
        inGamePlayer.setStrength(player.getStrength());
        inGamePlayer.setAgility(player.getAgility());
        inGamePlayer.setIntelligence(player.getIntelligence());

        return inGamePlayer;
    }
}
