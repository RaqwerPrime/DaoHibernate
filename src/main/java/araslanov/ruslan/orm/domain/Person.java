package araslanov.ruslan.orm.domain;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "PERSONS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {
    @EmbeddedId
    private PersonId id;

    @Column(name = "number", nullable = false, length = 15)
    private String phoneNumber;

    @Column(name = "city_of_living", nullable = false, length = 50)
    private String cityOfLiving;

    public Person(String name, String surname, Integer age, String phoneNumber, String cityOfLiving) {
        this.id = new PersonId(name, surname, age);
        this.phoneNumber = phoneNumber;
        this.cityOfLiving = cityOfLiving;
    }
}
