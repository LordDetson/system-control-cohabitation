package by.babanin.scc.domain.dto;

import by.babanin.scc.domain.User;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.javamoney.moneta.Money;

import javax.money.CurrencyUnit;
import javax.money.format.MonetaryAmountFormat;
import javax.money.format.MonetaryFormats;
import java.util.List;
import java.util.Locale;
import java.util.StringJoiner;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor(force = true)
@RequiredArgsConstructor
public class ProductDto {

    UUID id;

    @NonNull
    String name;

    @NonNull
    Byte quantity;

    Money cost;

    Double dCost;

    CurrencyUnit currencyUnit;

    @NonNull
    List<User> owners;

    public Money getCost() {
        return Money.of(dCost, currencyUnit);
    }

    public Money 

    public String getFormattedCost(Locale locale) {
        Money moneyCost = getCost();
        MonetaryAmountFormat amountFormat = MonetaryFormats.getAmountFormat(locale);
        return amountFormat.format(moneyCost);
    }

    public String getFormattedOwners() {
        StringJoiner stringJoiner = new StringJoiner(", ");
        owners.stream()
                .map(User::getFullName)
                .forEach(stringJoiner::add);
        return stringJoiner.toString();
    }
}
