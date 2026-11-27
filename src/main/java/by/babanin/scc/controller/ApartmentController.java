package by.babanin.scc.controller;

import by.babanin.scc.controller.converter.FormEntityConverter;
import by.babanin.scc.domain.dto.AddressDto;
import by.babanin.scc.domain.dto.ApartmentDto;
import by.babanin.scc.domain.Address;
import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.User;
import by.babanin.scc.service.ApartmentDashboardType;
import by.babanin.scc.service.ApartmentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@Controller
@RequestMapping("/apartments")
public class ApartmentController {

    private final ApartmentService apartmentService;
    private final FormEntityConverter<AddressDto, Address> addressConverter;
    private final FormEntityConverter<ApartmentDto, Apartment> apartmentConverter;

    public ApartmentController(
            ApartmentService apartmentService,
            FormEntityConverter<AddressDto, Address> addressConverter,
            FormEntityConverter<ApartmentDto, Apartment> apartmentConverter
    ) {
        this.apartmentService = apartmentService;
        this.addressConverter = addressConverter;
        this.apartmentConverter = apartmentConverter;
    }

    @GetMapping
    public String apartmentsDashboard(
            @RequestParam String type,
            @AuthenticationPrincipal User user,
            Model model
    ) {
        ApartmentDashboardType dashboardType = ApartmentDashboardType.valueOf(type);
        model.addAttribute("title", dashboardType.getTitle());
        model.addAttribute("edit", dashboardType.isEditApartments());
        Set<Apartment> apartments = apartmentService.getApartmentsByDashboardType(user, dashboardType);
        Set<ApartmentDto> apartmentDtos = apartmentConverter.convertToDtoSet(apartments);
        if (apartments.isEmpty()) {
            model.addAttribute("warningMessage", dashboardType.getEmptyApartmentsMessage());
        } else {
            model.addAttribute("apartments", apartmentDtos);
        }
        return "apartmentsDashboard";
    }

    @GetMapping("/add")
    public String beginAdd(Model model) {
        model.addAttribute("title", "Create Apartment");
        model.addAttribute("urlAction", "add");
        model.addAttribute("textButton", "Create");
        model.addAttribute("address", new AddressDto());
        return "apartmentForm";
    }

    @PostMapping("/add")
    public String commitAdd(
            @ModelAttribute AddressDto addressDto,
            @AuthenticationPrincipal User user
    ) {
        Address address = addressConverter.convertToEntity(addressDto);
        apartmentService.add(address, user);
        return "redirect:/apartments?type=" + ApartmentDashboardType.MANAGED.name();
    }

    @GetMapping("/{id}/edit")
    public String beginEdit(
            @PathVariable Long id,
            Model model
    ) {
        AddressDto addressDto = addressConverter.convertToDto(apartmentService.get(id).getAddress());
        model.addAttribute("title", "Edit Apartment");
        model.addAttribute("urlAction", id + "/edit");
        model.addAttribute("textButton", "Save");
        model.addAttribute("address", addressDto);
        return "apartmentForm";
    }

    @PostMapping("/{id}/edit")
    public String commitEdit(
            @PathVariable Long id,
            @ModelAttribute AddressDto addressDto
    ) {
        Address address = addressConverter.convertToEntity(addressDto);
        apartmentService.updateAddress(id, address);
        return "redirect:/apartments?type=" + ApartmentDashboardType.MANAGED.name();
    }

    @GetMapping("/{id}/delete")
    public String commitDelete(@PathVariable Long id) {
        apartmentService.delete(id);
        return "redirect:/apartments?type=" + ApartmentDashboardType.MANAGED.name();
    }
}
