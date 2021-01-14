package by.babanin.scc.controller.form;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.util.StringUtils;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressForm {
    Long id;
    String country;
    String city;
    String area;
    String street;
    Short houseNumber;
    String hullSymbol;
    Short roomNumber;
    Byte downstairsNumber;
    Byte floorNumber;
    String postcode;

    public String getFormattedAddress() {
        StringBuilder stringBuilder = new StringBuilder()
                .append(street).append(", ")
                .append(houseNumber);
        if(StringUtils.hasText(hullSymbol)) {
            stringBuilder.append("-").append(hullSymbol);
        }
        stringBuilder.append("-").append(roomNumber);
        return stringBuilder.toString();
    }
}
