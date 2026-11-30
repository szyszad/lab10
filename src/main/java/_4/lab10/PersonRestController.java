package _4.lab10.controller;

import _4.lab10.model.Person;
import _4.lab10.service.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PersonRestController {

    private final PersonService personService;

    public PersonRestController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/people")
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    @GetMapping("/person/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        try {
            Person person = personService.getPerson(index);
            return ResponseEntity.ok(person);
        } catch (IndexOutOfBoundsException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/person")
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    @PutMapping("/person/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index, @RequestBody Person person) {
        try {
            personService.setPerson(index, person);
            return ResponseEntity.ok(person);
        } catch (IndexOutOfBoundsException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/person/{index}")
    public ResponseEntity<Void> removePerson(@PathVariable int index) {
        try {
            personService.removePerson(index);
            return ResponseEntity.noContent().build();
        } catch (IndexOutOfBoundsException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}