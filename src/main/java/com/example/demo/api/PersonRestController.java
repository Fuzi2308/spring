package com.example.demo.api;

import com.example.demo.model.Person;
import com.example.demo.service.PersonNotFoundException;
import com.example.demo.service.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonRestController {

    private final PersonService personService;

    public PersonRestController(PersonService personService) {
        this.personService = personService;
    }

    // GET /api/people
    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    // GET /api/people/{index}
    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        try {
            Person person = personService.getPerson(index);
            return ResponseEntity.ok(person);
        } catch (PersonNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/people
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    // PUT /api/people/{index}
    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index,
                                               @RequestBody Person updated) {
        try {
            personService.setPerson(index, updated);
            return ResponseEntity.ok(updated);
        } catch (PersonNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/people/{index}
    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index) {
        try {
            personService.removePerson(index);
            return ResponseEntity.noContent().build();
        } catch (PersonNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
