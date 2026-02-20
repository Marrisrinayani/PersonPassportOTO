package org.example.mapping.Controller;


import org.example.mapping.Model.Team;
import org.example.mapping.Service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/team")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @GetMapping
    public List<Team> getAll()
    {
        return teamService.getAll();
    }
    @PostMapping
    public Team addTeam(@RequestBody Team team)
    {
        return teamService.addTeam(team);
    }
    @GetMapping("/{id}")
    public Team getPlayerById(@PathVariable
    Long id)
    {
        return teamService.findById(id);
    }
//    @GetMapping("/bind/{playerId}/{teamId}")
//    public Team bindPlayerToTeam(@PathVariable Long playerId, @PathVariable Long teamId)
//    {
//        return teamService.bindPlayerByTeam(playerId,teamId);
//    }

}
