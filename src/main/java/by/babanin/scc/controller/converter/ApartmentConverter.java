package by.babanin.scc.controller.converter;

import by.babanin.scc.domain.dto.AddressDto;
import by.babanin.scc.domain.dto.ApartmentDto;
import by.babanin.scc.domain.dto.UserDto;
import by.babanin.scc.domain.Address;
import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.User;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ApartmentConverter implements FormEntityConverter<ApartmentDto, Apartment> {

    private final FormEntityConverter<AddressDto, Address> addressConverter;
    private final FormEntityConverter<UserDto, User> userConverter;

    public ApartmentConverter(
            FormEntityConverter<AddressDto, Address> addressConverter,
            FormEntityConverter<UserDto, User> userConverter
    ) {
        this.addressConverter = addressConverter;
        this.userConverter = userConverter;
    }

    @Override
    public Apartment convertToEntity(ApartmentDto apartmentDto) {
        Set<User> cohabitants = userConverter.convertToEntitySet(apartmentDto.getCohabitants());
        Set<User> managers = userConverter.convertToEntitySet(apartmentDto.getManagers());
        return Apartment.builder()
                .id(apartmentDto.getId())
                .address(addressConverter.convertToEntity(apartmentDto.getAddress()))
                .cohabitants(cohabitants)
                .managers(managers)
                .build();
    }

    @Override
    public List<Apartment> convertToEntityList(Collection<ApartmentDto> apartmentDtos) {
        return convertToEntityStream(apartmentDtos).collect(Collectors.toList());
    }

    @Override
    public Set<Apartment> convertToEntitySet(Collection<ApartmentDto> apartmentDtos) {
        return convertToEntityStream(apartmentDtos).collect(Collectors.toSet());
    }

    @Override
    public Stream<Apartment> convertToEntityStream(Collection<ApartmentDto> apartmentDtos) {
        return apartmentDtos.stream()
                .map(this::convertToEntity);
    }

    @Override
    public ApartmentDto convertToDto(Apartment apartment) {
        Set<UserDto> cohabitants = userConverter.convertToDtoSet(apartment.getCohabitants());
        Set<UserDto> managers = userConverter.convertToDtoSet(apartment.getManagers());
        return ApartmentDto.builder()
                .id(apartment.getId())
                .address(addressConverter.convertToDto(apartment.getAddress()))
                .cohabitants(cohabitants)
                .managers(managers)
                .build();
    }

    @Override
    public List<ApartmentDto> convertToDtoList(Collection<Apartment> apartments) {
        return convertToDtoStream(apartments).collect(Collectors.toList());
    }

    @Override
    public Set<ApartmentDto> convertToDtoSet(Collection<Apartment> apartments) {
        return convertToDtoStream(apartments).collect(Collectors.toSet());
    }

    @Override
    public Stream<ApartmentDto> convertToDtoStream(Collection<Apartment> apartments) {
        return apartments.stream()
                .map(this::convertToDto);
    }
}
