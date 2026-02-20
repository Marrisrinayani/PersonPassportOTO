package org.example.mapping.Repo;

import org.example.mapping.Model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepo extends JpaRepository<Team,Long> {
}
