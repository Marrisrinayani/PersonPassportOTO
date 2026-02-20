package org.example.mapping.Controller;


import org.example.mapping.Model.Player;
import org.example.mapping.Service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/player")
public class PlayerController {
    @Autowired
    PlayerService playerService;
    @GetMapping
    public List<Player> getAll()
    {
        return playerService.getAll();
    }
    @PostMapping
    public Player addPlayer(@RequestBody    Player player)
    {
        return playerService.addPlayer(player);
    }
    @GetMapping("/{id}")
    public Player getPlayerById(@PathVariable long id)
    {
        return playerService.findById(id);
    }
    @GetMapping("/bind/{teamId}/{playerId}")
    public Player bindTeamToPlayer(@PathVariable Long teamId, @PathVariable Long playerId)
    {
        return playerService.bindTeamByPlayer(teamId,playerId);
    }

}
