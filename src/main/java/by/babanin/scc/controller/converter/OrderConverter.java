package by.babanin.scc.controller.converter;

import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.Order;
import by.babanin.scc.domain.Product;
import by.babanin.scc.domain.User;
import by.babanin.scc.domain.dto.ApartmentDto;
import by.babanin.scc.domain.dto.OrderDto;
import by.babanin.scc.domain.dto.ProductDto;
import by.babanin.scc.domain.dto.UserDto;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class OrderConverter implements FormEntityConverter<OrderDto, Order> {

    private final FormEntityConverter<ProductDto, Product> productConverter;
    private final FormEntityConverter<UserDto, User> userConverter;
    private final FormEntityConverter<ApartmentDto, Apartment> apartmentConverter;

    public OrderConverter(FormEntityConverter<ProductDto, Product> productConverter,
                          FormEntityConverter<UserDto, User> userConverter,
                          FormEntityConverter<ApartmentDto, Apartment> apartmentConverter) {
        this.productConverter = productConverter;
        this.userConverter = userConverter;
        this.apartmentConverter = apartmentConverter;
    }

    @Override
    public Order convertToEntity(OrderDto orderDto) {
        Order order = Order.builder()
                .id(orderDto.getId())
                .products(productConverter.convertToEntityList(orderDto.getProducts()))
                .status(orderDto.getStatus())
                .publisher(userConverter.convertToEntity(orderDto.getPublisher()))
                .executor(userConverter.convertToEntity(orderDto.getExecutor()))
                .publishedDate(orderDto.getPublishedDate())
                .completedDate(orderDto.getCompletedDate())
                .apartment(apartmentConverter.convertToEntity(orderDto.getApartment()))
                .build();
        return order;
    }

    @Override
    public List<Order> convertToEntityList(Collection<OrderDto> orderDtos) {
        return convertToEntityStream(orderDtos).collect(Collectors.toList());
    }

    @Override
    public Set<Order> convertToEntitySet(Collection<OrderDto> orderDtos) {
        return convertToEntityStream(orderDtos).collect(Collectors.toSet());
    }

    @Override
    public Stream<Order> convertToEntityStream(Collection<OrderDto> orderDtos) {
        return orderDtos.stream()
                .map(this::convertToEntity);
    }

    @Override
    public OrderDto convertToDto(Order order) {
        OrderDto orderDto = OrderDto.builder()
                .id(order.getId())
                .products(productConverter.convertToDtoList(order.getProducts()))
                .status(order.getStatus())
                .publisher(userConverter.convertToDto(order.getPublisher()))
                .executor(userConverter.convertToDto(order.getExecutor()))
                .publishedDate(order.getPublishedDate())
                .completedDate(order.getCompletedDate())
                .apartment(apartmentConverter.convertToDto(order.getApartment()))
                .build();
        return orderDto;
    }

    @Override
    public List<OrderDto> convertToDtoList(Collection<Order> orders) {
        return convertToDtoStream(orders).collect(Collectors.toList());
    }

    @Override
    public Set<OrderDto> convertToDtoSet(Collection<Order> orders) {
        return convertToDtoStream(orders).collect(Collectors.toSet());
    }

    @Override
    public Stream<OrderDto> convertToDtoStream(Collection<Order> orders) {
        return orders.stream()
                .map(this::convertToDto);
    }
}
