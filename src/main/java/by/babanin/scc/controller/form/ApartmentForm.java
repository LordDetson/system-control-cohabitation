package by.babanin.scc.controller.form;

import java.util.Set;

import lombok.*;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Builder
@NoArgsConstructor(force = true)
@AllArgsConstructor
@RequiredArgsConstructor
public class ApartmentForm {

    Long id;

    @NonNull
    AddressForm address;

    Set<UserForm> managers;

    Set<UserForm> cohabitants;

    public String getFormattedAddress() {
        return address.getFormattedAddress();
    }
}
