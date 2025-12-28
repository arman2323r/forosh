package foroosh.model.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
@ToString
@SuperBuilder
public class Customer {
    private Long id;
    private String name;
    private String family;
    private LocalDate birthDate;
    private String phoneNumber;
    private String gender;
    private String city;


    public Customer(String name, String family, LocalDate birthDate, String phoneNumber, String gender, String city) {
        this.name = name;
        this.family = family;
        this.birthDate = birthDate;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.city = city;
    }
}
