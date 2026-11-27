package by.babanin.scc.domain;

import lombok.*;
import lombok.experimental.FieldDefaults;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Order {

    @Id
    @GeneratedValue
    UUID id;

    @OneToMany(mappedBy = "order")
    @Column(nullable = false)
    List<Product> products;

    @Column(nullable = false)
    Status status;

    @ManyToOne
    @JoinColumn(name = "publisher_id", nullable = false)
    User publisher;

    @ManyToOne
    @JoinColumn(name = "executor_id")
    User executor;

    @Column(nullable = false)
    LocalDate publishedDate;

    LocalDate completedDate;

    @ManyToOne
    @JoinColumn(name = "apartment_id", nullable = false)
    Apartment apartment;

    @FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
    @Getter
    @AllArgsConstructor
    public enum Status {
        PUBLISHED("published"),
        IN_PROGRESS("in progress"),
        COMPLETED("completed"),
        REJECTED("rejected");

        String value;
    }
}
