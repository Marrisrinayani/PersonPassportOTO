package org.example.mapping.Repo;

import org.example.mapping.Model.Passport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassportRepo extends JpaRepository<Passport,Long>
{

}
