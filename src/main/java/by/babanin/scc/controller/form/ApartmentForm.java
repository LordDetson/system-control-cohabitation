package by.babanin.scc.controller.form;

import java.util.Set;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApartmentForm {
    private Long id;
    private AddressForm address;
    private Set<UserForm> managers;
    private Set<UserForm> cohabitants;

    public String getFormattedAddress() {
        return address.getFormattedAddress();
    }
}
