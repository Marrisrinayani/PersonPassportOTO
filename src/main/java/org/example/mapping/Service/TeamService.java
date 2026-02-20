package org.example.mapping.Service;


import org.example.mapping.Model.Team;
import org.example.mapping.Repo.PlayerRepo;
import org.example.mapping.Repo.TeamRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService
{
    @Autowired
    TeamRepo teamRepo;
    @Autowired
    PlayerRepo playerRepo;
    public List<Team> getAll()
    {
        return teamRepo.findAll();

    }
    public Team addTeam(Team team)
    {
        return teamRepo.save(team);
    }
    public Team findById(Long id)
    {
        return teamRepo.findById(id).orElse(null);
    }



}
