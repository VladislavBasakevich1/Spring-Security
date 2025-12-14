package ru.netology.spring_security.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.netology.spring_security.entity.Person;
import ru.netology.spring_security.service.ServiceHib;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
public class ControllerHib {

    private final ServiceHib serviceHib;

    @GetMapping("/persons/welcome")
    public String welcome() {
        return "Welcome";
    }

    @GetMapping("/persons/all-persons")
    public List<Person> getAllPersons() {

        return serviceHib.getAllPersons();
    }

    @GetMapping("/persons/by-city")
    public List<Person> getPersons(@RequestParam("city") String city) {
        return serviceHib.getPersons(city);
    }

    @GetMapping("/persons/find-name-surname")
    public Optional<Person> getPersons(@RequestParam("name") String name,
                                       @RequestParam("surname") String surname) {
        return serviceHib.getPersonByNameAndSurname(name, surname);
    }

    @GetMapping("/persons/find-age")
    public List<Person> getPersons(@RequestParam("age") int age) {
        return serviceHib.getPersonsYoungerThan(age);
    }

    @PostMapping("/persons/add")
    public Person add(@RequestBody Person person) {
        return serviceHib.savePerson(person);
    }
}


