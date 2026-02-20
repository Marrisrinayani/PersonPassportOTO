package org.example.mapping.Controller;

import org.example.mapping.Model.Passport;
import org.example.mapping.Model.Person;
import org.example.mapping.Service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController
{
    @Autowired
    PersonService personService;

    @GetMapping
    public List<Person> getAll()
    {
        return personService.getAll();
    }

    @PostMapping
    public Person addPerson(@RequestBody Person person)
    {
        return personService.addPerson(person);
    }

    @GetMapping("/{id}")
    public Person getById(@PathVariable Long id)
    {
        return personService.findById(id);
    }

    @GetMapping("/passport/{id}")
    public Passport getPassportByPersonId(@PathVariable Long id)
    {
        return personService.getPassportByPersonId(id);
    }

    @GetMapping("/bind/{personId}/{passportId}")
    public Person bindPassportToPerson(
            @PathVariable Long personId,
            @PathVariable Long passportId)
    {
        return personService.bindPassportByPerson(personId,passportId);
    }
}