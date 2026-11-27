package by.babanin.scc.config;

import by.babanin.scc.controller.converter.*;
import by.babanin.scc.domain.*;
import by.babanin.scc.domain.dto.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class AppConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public FormEntityConverter<UserDto, User> userConverter() {
        return new UserConverter();
    }

    @Bean
    public FormEntityConverter<AddressDto, Address> addressConverter() {
        return new AddressConverter();
    }

    @Bean
    FormEntityConverter<ApartmentDto, Apartment> apartmentConverter(
            FormEntityConverter<AddressDto, Address> addressConverter,
            FormEntityConverter<UserDto, User> userConverter
    ) {
        return new ApartmentConverter(addressConverter, userConverter);
    }

    @Bean
    public FormEntityConverter<ProductDto, Product> productConverter() {
        return new ProductConverter();
    }

    @Bean
    public FormEntityConverter<OrderDto, Order> orderConverter(
            FormEntityConverter<ProductDto, Product> productConverter,
            FormEntityConverter<UserDto, User> userConverter,
            FormEntityConverter<ApartmentDto, Apartment> apartmentConverter
    ) {
        return new OrderConverter(productConverter, userConverter, apartmentConverter);
    }
}
