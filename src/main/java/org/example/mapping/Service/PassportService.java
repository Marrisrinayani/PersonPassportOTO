package org.example.mapping.Service;

import org.example.mapping.Model.Passport;
import org.example.mapping.Model.Person;
import org.example.mapping.Repo.PassportRepo;
import org.example.mapping.Repo.PersonRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class PassportService
{
    @Autowired
    private PassportRepo passportRepo;
    private PersonRepo personRepo;
    public PassportService(PassportRepo passportRepo, PersonRepo personRepo) {
        this.passportRepo = passportRepo;
        this.personRepo = personRepo;
    }
    public List<Passport> findAll()
    {
        return passportRepo.findAll();
    }
    public  Passport findById(Long id)
    {
        return passportRepo.findById(id).orElse(null);
    }
    public Passport addPassport(Passport passport)
    {
        Person p = passport.getPerson();
        if(p == null)
        {
            return passportRepo.save(passport);
        }
        p = personRepo.save(p);
        passport.setPerson(p);
        return passportRepo.save(passport);
    }
    public Person getPersonByPassportId(Long id)
    {
        return passportRepo.findById(id).orElse(null).getPerson();
    }
    public Passport bindPersonToPassport(Long passportId,Long personId)
    {
        Passport passport=passportRepo.findById(passportId).orElse(null);
        Person person= personRepo.findById(personId).orElse(null);
        passport.setPerson(person);
        return passportRepo.save(passport);
    }

}
