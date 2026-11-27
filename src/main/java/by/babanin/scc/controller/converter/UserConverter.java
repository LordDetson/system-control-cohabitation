package by.babanin.scc.controller.converter;

import by.babanin.scc.domain.dto.UserDto;
import by.babanin.scc.domain.SupportCurrency;
import by.babanin.scc.domain.User;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UserConverter implements FormEntityConverter<UserDto, User> {
    @Override
    public User convertToEntity(UserDto userDto) {
        return User.builder()
                .id(userDto.getId())
                .firstName(userDto.getFirstName())
                .lastName(userDto.getLastName())
                .username(userDto.getUsername())
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .currency(userDto.getCurrency() != null ? userDto.getCurrency().get() : null)
                .build();
    }

    @Override
    public List<User> convertToEntityList(Collection<UserDto> userDtos) {
        return convertToEntityStream(userDtos).collect(Collectors.toList());
    }

    @Override
    public Set<User> convertToEntitySet(Collection<UserDto> userDtos) {
        return convertToEntityStream(userDtos).collect(Collectors.toSet());
    }

    @Override
    public Stream<User> convertToEntityStream(Collection<UserDto> userDtos) {
        return userDtos.stream()
                .map(this::convertToEntity);
    }

    @Override
    public UserDto convertToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .username(user.getUsername())
                .email(user.getEmail())
                .currency(SupportCurrency.find(user.getCurrency()))
                .build();
    }

    @Override
    public List<UserDto> convertToDtoList(Collection<User> users) {
        return convertToDtoStream(users).collect(Collectors.toList());
    }

    @Override
    public Set<UserDto> convertToDtoSet(Collection<User> users) {
        return convertToDtoStream(users).collect(Collectors.toSet());
    }

    @Override
    public Stream<UserDto> convertToDtoStream(Collection<User> users) {
        return users.stream()
                .map(this::convertToDto);
    }
}
