package ru.netology.spring_security.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.netology.spring_security.entity.Person;
import ru.netology.spring_security.entity.PersonId;

import java.util.List;
import java.util.Optional;

@Repository
public interface RepositoryHib extends CrudRepository<Person, PersonId> {

    List<Person> getPersonsByCity(String city);


    List<Person> findByPersonId_AgeLessThanOrderByPersonId_AgeAsc(int age);


    Optional<Person> findByPersonId_NameAndPersonId_Surname(String name, String surname);


}


