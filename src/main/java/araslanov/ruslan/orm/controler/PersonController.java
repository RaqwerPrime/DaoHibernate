package araslanov.ruslan.orm.controler;

import araslanov.ruslan.orm.domain.Person;
import araslanov.ruslan.orm.repository.PersonRepository;
import jakarta.annotation.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonController {
    private final PersonRepository personRepository;


    @GetMapping("/hello")
    public ResponseEntity<String> getHello() {
        return ResponseEntity.ok("Привет!!!");
    }

    @GetMapping("/by")
    public ResponseEntity<String> getBy() {
        return ResponseEntity.ok("Пока!!!");
    }


    @GetMapping("/by-city")
    @Secured("ROLE_READ")
    public ResponseEntity<List<Person>> getPersonsByCity(@RequestParam String city) {
        List<Person> persons = personRepository.findByCityOfLiving(city);
        return ResponseEntity.ok(persons);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Person>> getAllPersons() {
        return ResponseEntity.ok(personRepository.findAll());
    }

    @GetMapping("/younger-than")
    @RolesAllowed("WRITE")
    public ResponseEntity<List<Person>> getPersonYoungerThan(@RequestParam Integer age) {
        List<Person> persons = personRepository.findByIdAgeLessThanOrderByIdAgeAsc(age);
        return ResponseEntity.ok(persons);
    }

    @GetMapping("/by-name-surname")
    @PreAuthorize("hasAnyRole('DELETE','WRITE')")
    public ResponseEntity<List<Person>> getPersonsByNameAndSurname(@RequestParam String name,
                                                                   @RequestParam String surname) {
        return personRepository.findByIdNameAndIdSurnameOptional(name, surname)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }

    @GetMapping("/my-profile")
    @PreAuthorize("#username == authentication.name")
    public ResponseEntity<String> getMyProfile(@RequestParam String username) {
        return ResponseEntity.ok("Профиль пользователя: " + username);
    }
}

