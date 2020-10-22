package by.babanin.scc.domain;

import by.babanin.scc.repository.converter.MoneyConverter;
import lombok.*;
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

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    @Size(min = 2, max = 50, message = "The first name can't be less than 2 or more than 50 characters")
    private String name;

    @Column(nullable = false)
    private Byte quantity;

    @Column(nullable = false)
    @Convert(converter = MoneyConverter.class)
    private Money cost;

    @Column(nullable = false)
    private LocalDate purchaseDate;

    @ManyToOne
    @JoinColumn(name="user_id", nullable=false)
    private User purchaser;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "product_owner",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> owners;

    public String getFormattedCost(Locale locale) {
        return MonetaryFormats.getAmountFormat(locale).format(getCost());
    }

    public String getFormattedPurchaseDate(Locale locale) {
        DateTimeFormatter shortFormatterByLocale = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)
                .withLocale(locale);
        return getPurchaseDate().format(shortFormatterByLocale);
    }
}
