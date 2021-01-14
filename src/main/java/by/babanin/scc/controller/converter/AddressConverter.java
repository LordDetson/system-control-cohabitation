package by.babanin.scc.controller.converter;

import by.babanin.scc.controller.form.AddressForm;
import by.babanin.scc.domain.Address;

public class AddressConverter implements FormEntityConverter<AddressForm, Address> {
    @Override
    public Address convertForm(AddressForm addressForm) {
        return Address.builder()
                .id(addressForm.getId())
                .country(addressForm.getCountry())
                .area(addressForm.getArea())
                .city(addressForm.getCity())
                .street(addressForm.getStreet())
                .houseNumber(addressForm.getHouseNumber())
                .hullSymbol(addressForm.getHullSymbol())
                .roomNumber(addressForm.getRoomNumber())
                .downstairsNumber(addressForm.getDownstairsNumber())
                .floorNumber(addressForm.getFloorNumber())
                .postcode(addressForm.getPostcode())
                .build();
    }

    @Override
    public AddressForm convertEntity(Address address) {
        return AddressForm.builder()
                .id(address.getId())
                .country(address.getCountry())
                .area(address.getArea())
                .city(address.getCity())
                .street(address.getStreet())
                .houseNumber(address.getHouseNumber())
                .hullSymbol(address.getHullSymbol())
                .roomNumber(address.getRoomNumber())
                .downstairsNumber(address.getDownstairsNumber())
                .floorNumber(address.getFloorNumber())
                .postcode(address.getPostcode())
                .build();
    }
}
