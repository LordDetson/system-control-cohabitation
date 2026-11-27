package by.babanin.scc.domain;

import by.babanin.scc.repository.converter.MoneyConverter;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.javamoney.moneta.Money;

import javax.money.format.MonetaryFormats;
import javax.persistence.*;
import javax.validation.constraints.Size;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue
    UUID id;

    @Column(nullable = false)
    @Size(min = 2, max = 50, message = "The first name can't be less than 2 or more than 50 characters")
    String name;

    @Column(nullable = false)
    Byte quantity;

    @Convert(converter = MoneyConverter.class)
    Money cost;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(
            name = "product_owner",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    List<User> owners;

    public String getFormattedCost(Locale locale) {
        return MonetaryFormats.getAmountFormat(locale).format(getCost());
    }
}
