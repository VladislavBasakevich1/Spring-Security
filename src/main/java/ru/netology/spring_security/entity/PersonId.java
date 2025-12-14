package ru.netology.spring_security.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Embeddable

public class PersonId implements Serializable {
    @Column(name = "Имя", nullable = false)
    private String name;
    @Column(name = "Фамилия", nullable = false)
    private String surname;
    @Column(name = "Возраст", nullable = false)
    private int age;
}
