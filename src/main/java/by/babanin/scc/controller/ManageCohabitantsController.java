package by.babanin.scc.controller;

import by.babanin.scc.controller.converter.FormEntityConverter;
import by.babanin.scc.domain.dto.ApartmentDto;
import by.babanin.scc.domain.dto.UserDto;
import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.User;
import by.babanin.scc.resource.ApartmentResource;
import by.babanin.scc.resource.UserResource;
import by.babanin.scc.service.ApartmentService;
import by.babanin.scc.service.CohabitantService;
import by.babanin.scc.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/apartments")
public class ManageCohabitantsController {

    private static final String redirectPageFormat = "redirect:/apartments/%d/manage-cohabitants";

    private final UserService userService;
    private final ApartmentService apartmentService;
    private final CohabitantService cohabitantService;
    private final FormEntityConverter<ApartmentDto, Apartment> apartmentConverter;
    private final FormEntityConverter<UserDto, User> userConverter;

    public ManageCohabitantsController(UserService userService,
                                       ApartmentService apartmentService,
                                       CohabitantService cohabitantService,
                                       FormEntityConverter<ApartmentDto, Apartment> apartmentConverter,
                                       FormEntityConverter<UserDto, User> userConverter) {
        this.userService = userService;
        this.apartmentService = apartmentService;
        this.cohabitantService = cohabitantService;
        this.apartmentConverter = apartmentConverter;
        this.userConverter = userConverter;
    }

    @GetMapping("/{id}/manage-cohabitants")
    public String beginManageCohabitants(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "1") int number,
            @RequestParam(required = false, defaultValue = "10") int size,
            @RequestParam(required = false, defaultValue = "ASC") Sort.Direction direction,
            @RequestParam(required = false, defaultValue = "firstName") String fieldName,
            Model model
    ) {
        Apartment apartment = apartmentService.get(id);
        ApartmentDto apartmentDto = apartmentConverter.convertToDto(apartment);
        Page<User> cohabitantsPage = userService.getCohabitantsByApartment(apartment, number, size, direction, fieldName);
        if (cohabitantsPage.isEmpty()) {
            model.addAttribute("warningMessage", ApartmentResource.HAS_NO_COHABITANTS.get());
        }
        model.addAttribute("apartment", apartmentDto);
        model.addAttribute("cohabitants", userConverter.convertToDtoList(cohabitantsPage.getContent()));
        model.addAttribute("currentPage", number);
        model.addAttribute("totalPages", cohabitantsPage.getTotalPages());
        model.addAttribute("totalElements", cohabitantsPage.getTotalElements());
        model.addAttribute("currentDirection", direction);
        model.addAttribute("currentFieldName", fieldName);
        return "manage-cohabitants";
    }

    @GetMapping("/{id}/search-cohabitant")
    public ModelAndView beginSearchCohabitant(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "") String searchValue,
            @RequestParam(required = false, defaultValue = "1") int number,
            @RequestParam(required = false, defaultValue = "10") int size,
            @RequestParam(required = false, defaultValue = "ASC") Sort.Direction direction,
            @RequestParam(required = false, defaultValue = "username") String fieldName
    ) {
        ModelAndView modelAndView = new ModelAndView("search-cohabitant");
        Apartment apartmentWithCohabitants = cohabitantService.getApartmentWithCohabitants(id);
        ApartmentDto apartmentDto = apartmentConverter.convertToDto(apartmentWithCohabitants);
        modelAndView.addObject("apartment", apartmentDto);
        modelAndView.addObject("users", Collections.emptyList());
        if (StringUtils.isEmpty(searchValue)) {
            modelAndView.addObject("warningMessage", UserResource.ENTER_USERNAME.get());
            return modelAndView;
        }
        Page<User> userPage = userService.getUsersPage(searchValue, number, size, direction, fieldName);
        List<User> users = new ArrayList<>(userPage.getContent());
        users.removeAll(apartmentWithCohabitants.getCohabitants());
        if (users.isEmpty()) {
            modelAndView.addObject("warningMessage", UserResource.NOT_FOUND.format(searchValue));
            return modelAndView;
        }
        modelAndView.addObject("users", userConverter.convertToDtoList(users));
        modelAndView.addObject("currentPage", number);
        modelAndView.addObject("totalPages", userPage.getTotalPages());
        modelAndView.addObject("totalElements", users.size());
        modelAndView.addObject("currentDirection", direction);
        modelAndView.addObject("currentFieldName", fieldName);
        modelAndView.addObject("currentSearchValue", searchValue);
        return modelAndView;
    }

    @GetMapping("/{apartmentId}/search-cohabitant/{userId}/add")
    public String commitAddCohabitant(
            @PathVariable Long apartmentId,
            @PathVariable Long userId
    ) {
        cohabitantService.addCohabitantToApartment(userId, apartmentId);
        return String.format(redirectPageFormat, apartmentId);
    }

    @GetMapping("/{apartmentId}/manage-cohabitants/{userId}/delete")
    public String commitDeleteCohabitant(
            @PathVariable Long apartmentId,
            @PathVariable Long userId
    ) {
        cohabitantService.deleteCohabitantFromApartment(userId, apartmentId);
        return String.format(redirectPageFormat, apartmentId);
    }
}
