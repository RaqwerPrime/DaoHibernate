package araslanov.ruslan.orm.repository;

import araslanov.ruslan.orm.domain.Person;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PersonRepository {
    @PersistenceContext
    private EntityManager entityManager;


    @Transactional(readOnly = true)
    public List<Person> getPersonsByCity(String city) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Person> query = cb.createQuery(Person.class);
        Root<Person> root = query.from(Person.class);

        Predicate cityPredicate = cb.equal(root.get("cityOfLiving"), city);

        query.select(root).where(cityPredicate);

        return entityManager.createQuery(query).getResultList();
    }

    @Transactional
    public Person save(Person person) {
        entityManager.persist(person);
        return person;
    }

    @Transactional(readOnly = true)
    public List<Person> findAll() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Person> query = cb.createQuery(Person.class);
        Root<Person> root = query.from(Person.class);
        query.select(root);
        return entityManager.createQuery(query).getResultList();
    }
}
