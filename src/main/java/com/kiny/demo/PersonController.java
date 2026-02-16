package com.kiny.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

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
}
