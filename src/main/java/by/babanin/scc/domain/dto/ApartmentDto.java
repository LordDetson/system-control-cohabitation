package by.babanin.scc.domain.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Builder
@NoArgsConstructor(force = true)
@AllArgsConstructor
@RequiredArgsConstructor
public class ApartmentDto {

    Long id;

    @NonNull
    AddressDto address;

    Set<UserDto> managers;

    Set<UserDto> cohabitants;

    public String getFormattedAddress() {
        return address.getFormattedAddress();
    }
}
