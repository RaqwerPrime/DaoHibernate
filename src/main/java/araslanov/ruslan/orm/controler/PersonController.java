package araslanov.ruslan.orm.controler;

import araslanov.ruslan.orm.domain.Person;
import araslanov.ruslan.orm.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonController {
    private final PersonRepository personRepository;


    @GetMapping("/by-city")
    public ResponseEntity<List<Person>> getPersonsByCity(@RequestParam String city) {
        List<Person> persons = personRepository.getPersonsByCity(city);
        return persons.isEmpty() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.ok(persons);
    }

    @GetMapping("/init-data")
    public ResponseEntity<String> initData() {
        if (personRepository.findAll().isEmpty()) {
            personRepository.save(new Person("Иван", "Иванов", 25, "+79991234567", "Moscow"));
            personRepository.save(new Person("Петр", "Петров", 30, "+79997654321", "Saint-Petersburg"));
            personRepository.save(new Person("Мария", "Сидорова", 28, "+79995556677", "Moscow"));
            personRepository.save(new Person("Анна", "Кузнецова", 22, "+79994443322", "Kazan"));
            personRepository.save(new Person("Сергей", "Смирнов", 35, "+79993332211", "Moscow"));
            return ResponseEntity.ok("✅ Тестовые данные добавлены!");
        }
        return ResponseEntity.ok("📊 Данные уже существуют!");
    }

    @GetMapping
    public ResponseEntity<List<Person>> getAllPersons() {
        List<Person> persons = personRepository.findAll();
        return persons.isEmpty() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.ok(persons);
    }

}
