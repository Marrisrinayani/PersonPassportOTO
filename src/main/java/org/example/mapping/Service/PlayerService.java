package org.example.mapping.Service;


import org.example.mapping.Model.Player;
import org.example.mapping.Model.Team;
import org.example.mapping.Repo.PlayerRepo;
import org.example.mapping.Repo.TeamRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class PlayerService {
    @Autowired
    PlayerRepo playerRepo;
    @Autowired
    TeamRepo teamRepo;
    public List<Player> getAll()
    {
        return playerRepo.findAll();
    }
    public Player addPlayer(@RequestBody Player player)
    {
        return playerRepo.save(player);
    }
    public Player findById(Long id)
    {
       return playerRepo.findById(id).orElse(null);
    }
    public Player bindTeamByPlayer(Long teamId, Long playerId) {

        Player player = playerRepo.findById(playerId).orElse(null);
        Team team = teamRepo.findById(teamId).orElse(null);

        if (player != null && team != null) {
            player.setTeam(team);
            return playerRepo.save(player);
        }

        return null;
    }

}
