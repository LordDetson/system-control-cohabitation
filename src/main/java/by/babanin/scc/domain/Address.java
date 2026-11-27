package by.babanin.scc.domain;

import lombok.*;
import lombok.experimental.FieldDefaults;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.validation.constraints.Size;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    @Id
    @GeneratedValue
    Long id;

    @Column(nullable = false)
    @Size(min = 3, max = 50, message = "The username can't be less than 3 or more than 50 characters")
    String country;

    @Column(nullable = false)
    @Size(min = 5, max = 50, message = "The username can't be less than 5 or more than 50 characters")
    String city;

    @Column(nullable = false)
    @Size(min = 3, max = 50, message = "The username can't be less than 3 or more than 50 characters")
    String area;

    @Column(nullable = false)
    @Size(min = 5, max = 50, message = "The username can't be less than 5 or more than 50 characters")
    String street;

    @Column(nullable = false)
    Short houseNumber;

    @Size(max = 5, message = "The username can't be more than 5 characters")
    String hullSymbol;

    @Column(nullable = false)
    Short roomNumber;

    @Column(nullable = false)
    Byte downstairsNumber;

    @Column(nullable = false)
    Byte floorNumber;

    @Column(nullable = false)
    @Size(min = 5, max = 50, message = "The username can't be less than 5 or more than 50 characters")
    String postcode;
}
