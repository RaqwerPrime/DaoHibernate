package araslanov.ruslan.orm.repository;

import araslanov.ruslan.orm.domain.Person;
import araslanov.ruslan.orm.domain.PersonId;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person , PersonId> {

    List<Person> findByCityOfLiving(String cityOfLiving);

    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(Integer age);

    List<Person> findByIdNameAndIdSurname(String name , String surname);

    //про дефолты нашел инфо в интернете!!!
    //используем сгенерированный метод!!
    default Optional<List<Person>> findByIdNameAndIdSurnameOptional(String name, String surname) {
        List<Person> result = findByIdNameAndIdSurname(name,surname);
        return result.isEmpty() ? Optional.empty() : Optional.of(result);
    }
}
