package by.babanin.scc.controller;

import by.babanin.scc.controller.converter.FormEntityConverter;
import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.Order;
import by.babanin.scc.domain.User;
import by.babanin.scc.domain.dto.ApartmentDto;
import by.babanin.scc.domain.dto.OrderDto;
import by.babanin.scc.resource.ApartmentResource;
import by.babanin.scc.service.ApartmentService;
import by.babanin.scc.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("apartments/{id}/orders")
public class OrderController {

    private final OrderService orderService;
    private final ApartmentService apartmentService;
    private final FormEntityConverter<ApartmentDto, Apartment> apartmentConverter;
    private final FormEntityConverter<OrderDto, Order> orderConverter;

    public OrderController(OrderService orderService,
                           ApartmentService apartmentService,
                           FormEntityConverter<ApartmentDto, Apartment> apartmentConverter,
                           FormEntityConverter<OrderDto, Order> orderConverter) {
        this.orderService = orderService;
        this.apartmentService = apartmentService;
        this.apartmentConverter = apartmentConverter;
        this.orderConverter = orderConverter;
    }

    @GetMapping
    public String getAll(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "1") int number,
            @RequestParam(required = false, defaultValue = "10") int size,
            @RequestParam(required = false, defaultValue = "ASC") Sort.Direction direction,
            @RequestParam(required = false, defaultValue = "publishedDate") String fieldName,
            Model model) {
        Apartment apartment = apartmentService.get(id);
        ApartmentDto apartmentDto = apartmentConverter.convertToDto(apartment);
        Page<Order> orderPage = orderService.getPageByApartment(apartment, number, size, direction, fieldName);
        if (orderPage.isEmpty()) {
            model.addAttribute("warningMessage", ApartmentResource.HAS_NO_ORDERS);
        }
        List<OrderDto> orderDtos = orderConverter.convertToDtoList(orderPage.getContent());
        model.addAttribute("apartment", apartmentDto);
        model.addAttribute("orders", orderConverter.convertToDtoList(orderPage.getContent()));
        model.addAttribute("currentPage", number);
        model.addAttribute("totalPages", orderPage.getTotalPages());
        model.addAttribute("totalElements", orderPage.getTotalElements());
        model.addAttribute("currentDirection", direction);
        model.addAttribute("currentFieldName", fieldName);
        return "orders";
    }
}
