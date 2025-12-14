package ru.netology.spring_security.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.spring_security.entity.Person;
import ru.netology.spring_security.repository.RepositoryHib;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor

public class ServiceHib {

    private final RepositoryHib repositoryHib;

    public List<Person> getPersons(String city) {
        return repositoryHib.getPersonsByCity(city);
    }

    public List<Person> getPersonsYoungerThan(int age) {
        return repositoryHib.findByPersonId_AgeLessThanOrderByPersonId_AgeAsc(age);
    }

    public Optional<Person> getPersonByNameAndSurname(String name, String surname) {
        return repositoryHib.findByPersonId_NameAndPersonId_Surname(name, surname);
    }

    public Person savePerson(Person person) {
        return repositoryHib.save(person);
    }

    public List<Person> getAllPersons() {
        return (List<Person>) repositoryHib.findAll();
    }
}