package ru.netology.spring_security.entity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PersonData implements CommandLineRunner {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void run(String[] args) {
        List<Person> persons = new ArrayList<>();
        persons.add(Person.builder()
                .personId(PersonId.builder()
                        .name("Anton")
                        .surname("Ivanov")
                        .age(23)
                        .build())
                .phoneNumber("234578")
                .city("MOSCOW")
                .build());
        persons.add(Person.builder()
                .personId(PersonId.builder()
                        .name("Petya")
                        .surname("Petrov")
                        .age(45)
                        .build())
                .phoneNumber("345659")
                .city("MOSCOW")
                .build());
        persons.add(Person.builder()
                .personId(PersonId.builder()
                        .name("Anya")
                        .surname("Simonova")
                        .age(15)
                        .build())
                .phoneNumber("658732")
                .city("ABAKAN")
                .build());
        persons.add(Person.builder()
                .personId(PersonId.builder()
                        .name("Liza")
                        .surname("Gromova")
                        .age(34)
                        .build())
                .phoneNumber("547667")
                .city("TVER")
                .build());

        persons.forEach(person -> entityManager.persist(person));

    }
}
