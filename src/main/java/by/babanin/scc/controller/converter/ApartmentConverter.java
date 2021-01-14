package by.babanin.scc.controller.converter;

import java.util.Set;
import java.util.stream.Collectors;

import by.babanin.scc.controller.form.AddressForm;
import by.babanin.scc.controller.form.ApartmentForm;
import by.babanin.scc.controller.form.UserForm;
import by.babanin.scc.domain.Address;
import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.User;

public class ApartmentConverter implements FormEntityConverter<ApartmentForm, Apartment> {

    private final FormEntityConverter<AddressForm, Address> addressConverter;
    private final FormEntityConverter<UserForm, User> userConverter;

    public ApartmentConverter(
            FormEntityConverter<AddressForm, Address> addressConverter,
            FormEntityConverter<UserForm, User> userConverter
    ) {
        this.addressConverter = addressConverter;
        this.userConverter = userConverter;
    }

    @Override
    public Apartment convertForm(ApartmentForm apartmentForm) {
        Set<User> cohabitants = apartmentForm.getCohabitants().stream()
                .map(userConverter::convertForm)
                .collect(Collectors.toSet());
        Set<User> managers = apartmentForm.getManagers().stream()
                .map(userConverter::convertForm)
                .collect(Collectors.toSet());
        return Apartment.builder()
                .id(apartmentForm.getId())
                .address(addressConverter.convertForm(apartmentForm.getAddress()))
                .cohabitants(cohabitants)
                .managers(managers)
                .build();
    }

    @Override
    public ApartmentForm convertEntity(Apartment apartment) {
        Set<UserForm> cohabitants = apartment.getCohabitants().stream()
                .map(userConverter::convertEntity)
                .collect(Collectors.toSet());
        Set<UserForm> managers = apartment.getManagers().stream()
                .map(userConverter::convertEntity)
                .collect(Collectors.toSet());
        return ApartmentForm.builder()
                .id(apartment.getId())
                .address(addressConverter.convertEntity(apartment.getAddress()))
                .cohabitants(cohabitants)
                .managers(managers)
                .build();
    }
}
