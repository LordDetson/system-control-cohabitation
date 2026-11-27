package by.babanin.scc.domain.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.util.StringUtils;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Builder
@NoArgsConstructor(force = true)
@AllArgsConstructor
@RequiredArgsConstructor
public class AddressDto {

    Long id;

    @NonNull
    String country;

    @NonNull
    String city;

    @NonNull
    String area;

    @NonNull
    String street;

    @NonNull
    Short houseNumber;

    String hullSymbol;

    @NonNull
    Short roomNumber;

    @NonNull
    Byte downstairsNumber;

    @NonNull
    Byte floorNumber;

    @NonNull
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
