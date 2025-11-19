package com.example.demo.service;

import com.example.demo.model.Person;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class PersonService {

    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    public Person getPerson(int index) {
        if (index < 0 || index >= people.size()) {
            throw new PersonNotFoundException(index);
        }
        return people.get(index);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public void setPerson(int index, Person person) {
        if (index < 0 || index >= people.size()) {
            throw new PersonNotFoundException(index);
        }
        people.set(index, person);
    }

    public void removePerson(int index) {
        if (index < 0 || index >= people.size()) {
            throw new PersonNotFoundException(index);
        }
        people.remove(index);
    }
}
