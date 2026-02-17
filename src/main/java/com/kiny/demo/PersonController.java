package com.kiny.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonController {

    @Autowired
    private PersonRepo personRepo;
    @PostMapping("/addPerson")
    public ResponseEntity<Person> createPerson(@RequestBody Person person){
        Person savedPerson = personRepo.save(person);
        return ResponseEntity.ok(savedPerson);
    }

    @PostMapping("/addPersonList")
    public List<Person> createPersonList(@RequestBody List<Person> person){
        return personRepo.saveAll(person);
    }

    @GetMapping("/getList")
    public ResponseEntity<List<Person>> getPersonRepo() {
        List<Person> persons = personRepo.findAll();
        return ResponseEntity.ok(persons);
    }

    @GetMapping("/getById/{id}")
    public Person getById(@PathVariable Long id) {
        return personRepo.findById(id).orElse(null);
    }

    @PutMapping("/putPerson/{id}")
    public Person getById(@PathVariable Long id, @RequestBody Person person) {
        Person existePerson = personRepo.findById(id).orElse(null);
        if (existePerson != null) {
            existePerson.setName(person.getName());
            existePerson.setEmail(person.getEmail());
            return personRepo.save(existePerson);
        }else {
            return null;
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Person> deleteById(@PathVariable Long id) {
        Person existePerson = personRepo.findById(id).orElse(null);
        if (existePerson != null) {
            personRepo.delete(existePerson);
        }else  {
            return null;
        }
        return ResponseEntity.ok(existePerson);
    }
}
