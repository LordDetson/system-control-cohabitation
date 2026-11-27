package by.babanin.scc.service;

import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.Order;
import by.babanin.scc.repository.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Page<Order> getPageByApartment(Apartment apartment, int number, int size, Sort.Direction direction, String fieldName) {
        PageRequest pageRequest = PageRequest.of(number - 1, size, direction, fieldName);
        return orderRepository.findByApartment(apartment, pageRequest);
    }
}
