package org.example.mapping.Service;


import org.example.mapping.Model.Passport;
import org.example.mapping.Model.Person;
import org.example.mapping.Repo.PassportRepo;
import org.example.mapping.Repo.PersonRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
@Service
public class PersonService
{
    @Autowired
    private PersonRepo personRepo;
    @Autowired
    private PassportRepo passportRepo;

    public List<Person> getAll()
    {
        return personRepo.findAll();
    }
    public Person addPerson(@RequestBody Person person)
    {
        return personRepo.save(person);
    }

    public Person findById(Long id)
    {
        return personRepo.findById(id).orElse(null);
    }
    public Passport getPassportByPersonId(Long id)
    {
        return personRepo.findById(id).orElse(null).getPassport();
    }
    public Person bindPassportByPerson(Long passportId,Long personId)
    {
        Person person = personRepo.findById(personId).orElse(null);
        Passport passport = passportRepo.findById(passportId).orElse(null);
        person.setPassport(passport);
        return personRepo.save(person);
    }
}
