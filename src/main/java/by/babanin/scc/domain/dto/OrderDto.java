package by.babanin.scc.domain.dto;

import by.babanin.scc.domain.Order;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor(force = true)
@RequiredArgsConstructor
public class OrderDto {

    UUID id;

    @NonNull
    List<ProductDto> products;

    @NonNull
    Order.Status status;

    @NonNull
    UserDto publisher;

    UserDto executor;

    @NonNull
    LocalDate publishedDate;

    LocalDate completedDate;

    @NonNull
    ApartmentDto apartment;
}
