package by.babanin.scc.domain;

import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.validation.constraints.Size;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false)
    @Size(min = 5, max = 50, message = "The username can't be less than 5 or more than 50 characters")
    private String city;

    @Column(nullable = false)
    @Size(min = 5, max = 50, message = "The username can't be less than 5 or more than 50 characters")
    private String street;

    @Column(nullable = false)
    @Size(min = 5, max = 50, message = "The username can't be less than 5 or more than 50 characters")
    private Short houseNumber;

    @Size(max = 3, message = "The username can't be more than 3 characters")
    private String hullSymbol;

    @Column(nullable = false)
    private Short roomNumber;

    @Column(nullable = false)
    private Byte downstairsNumber;

    @Column(nullable = false)
    private Byte floorNumber;

    @Column(nullable = false)
    @Size(min = 5, max = 50, message = "The username can't be less than 5 or more than 50 characters")
    private String postcode;
}
