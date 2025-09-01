package com.springwebflux.service;

import com.springwebflux.model.Person;
import com.springwebflux.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
public class PersonService {
    @Autowired
    private PersonRepository personRepository;

    public Flux<Person> getAllPersons() {
        return personRepository.findAll()
                .delayElements(Duration.ofMillis(300)); // Non-blocking delay per element
    }

    public Mono<Person> getPersonById(Long id) {
        return personRepository.findById(id)
                .delayElement(Duration.ofMillis(300)); // Non-blocking delay
    }

    public Mono<Person> createPerson(Person person) {
        return personRepository.save(person)
                .delayElement(Duration.ofMillis(300)); // Non-blocking delay
    }

    public Mono<Void> deletePerson(Long id) {
        return personRepository.deleteById(id)
                .delayElement(Duration.ofMillis(300)); // Non-blocking delay
    }

    public Mono<Person> updatePerson(Long id, Person person) {
        return personRepository.findById(id)
                .flatMap(existing -> {
                    existing.setName(person.getName());
                    existing.setAge(person.getAge());
                    return personRepository.save(existing);
                })
                .delayElement(Duration.ofMillis(300)); // Non-blocking delay
    }
}
