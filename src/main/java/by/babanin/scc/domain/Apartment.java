package by.babanin.scc.domain;

import lombok.*;
import lombok.experimental.FieldDefaults;

import javax.persistence.*;
import java.util.Set;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Apartment {

    @Id
    @GeneratedValue
    Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id", referencedColumnName = "id", nullable = false)
    Address address;

    @ManyToMany(cascade = CascadeType.DETACH)
    @JoinTable(
            name = "apartment_manager",
            joinColumns = @JoinColumn(name = "apartment_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    Set<User> managers;

    @ManyToMany(cascade = CascadeType.DETACH)
    @JoinTable(
            name = "apartment_cohabitant",
            joinColumns = @JoinColumn(name = "apartment_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    Set<User> cohabitants;
}
