package by.babanin.scc.controller.converter;

import by.babanin.scc.domain.dto.AddressDto;
import by.babanin.scc.domain.Address;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AddressConverter implements FormEntityConverter<AddressDto, Address> {

    @Override
    public Address convertToEntity(AddressDto addressDto) {
        return Address.builder()
                .id(addressDto.getId())
                .country(addressDto.getCountry())
                .area(addressDto.getArea())
                .city(addressDto.getCity())
                .street(addressDto.getStreet())
                .houseNumber(addressDto.getHouseNumber())
                .hullSymbol(addressDto.getHullSymbol())
                .roomNumber(addressDto.getRoomNumber())
                .downstairsNumber(addressDto.getDownstairsNumber())
                .floorNumber(addressDto.getFloorNumber())
                .postcode(addressDto.getPostcode())
                .build();
    }

    @Override
    public List<Address> convertToEntityList(Collection<AddressDto> addressDtos) {
        return convertToEntityStream(addressDtos).collect(Collectors.toList());
    }

    @Override
    public Set<Address> convertToEntitySet(Collection<AddressDto> addressDtos) {
        return convertToEntityStream(addressDtos).collect(Collectors.toSet());
    }

    @Override
    public Stream<Address> convertToEntityStream(Collection<AddressDto> addressDtos) {
        return addressDtos.stream()
                .map(this::convertToEntity);
    }

    @Override
    public AddressDto convertToDto(Address address) {
        return AddressDto.builder()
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

    @Override
    public List<AddressDto> convertToDtoList(Collection<Address> addresses) {
        return convertToDtoStream(addresses).collect(Collectors.toList());
    }

    @Override
    public Set<AddressDto> convertToDtoSet(Collection<Address> addresses) {
        return convertToDtoStream(addresses).collect(Collectors.toSet());
    }

    @Override
    public Stream<AddressDto> convertToDtoStream(Collection<Address> addresses) {
        return addresses.stream()
                .map(this::convertToDto);
    }
}
