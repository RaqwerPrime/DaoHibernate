package araslanov.ruslan.orm.repository;

import araslanov.ruslan.orm.domain.Person;
import araslanov.ruslan.orm.domain.PersonId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person , PersonId> {

    @Query("SELECT p FROM Person p WHERE p.cityOfLiving = :cityOfLiving")
    List<Person> findByCityOfLiving(@Param("cityOfLiving") String cityOfLiving);

    @Query("SELECT p FROM Person p WHERE p.id.age < :age ORDER BY p.id.age ASC")
    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(@Param("age") Integer age);

    @Query("SELECT p FROM Person p WHERE p.id.name = :name AND p.id.surname = :surname")
    List<Person> findByIdNameAndIdSurname(@Param("name") String name, @Param("surname") String surname);

    //про дефолты нашел инфо в интернете!!!
    //используем сгенерированный метод!!
    default Optional<List<Person>> findByIdNameAndIdSurnameOptional(String name, String surname) {
        List<Person> result = findByIdNameAndIdSurname(name,surname);
        return result.isEmpty() ? Optional.empty() : Optional.of(result);
    }
}
