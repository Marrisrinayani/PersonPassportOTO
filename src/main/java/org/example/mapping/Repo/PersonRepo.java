package org.example.mapping.Repo;

import org.example.mapping.Model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepo extends JpaRepository<Person,Long> {
}
