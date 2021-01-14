package by.babanin.scc.controller;

import by.babanin.scc.controller.converter.FormEntityConverter;
import by.babanin.scc.controller.form.AddressForm;
import by.babanin.scc.controller.form.ApartmentForm;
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
import java.util.stream.Collectors;

@Controller
@RequestMapping("/apartments")
public class ApartmentController {

    private final ApartmentService apartmentService;
    private final FormEntityConverter<AddressForm, Address> addressConverter;
    private final FormEntityConverter<ApartmentForm, Apartment> apartmentConverter;

    public ApartmentController(
            ApartmentService apartmentService,
            FormEntityConverter<AddressForm, Address> addressConverter,
            FormEntityConverter<ApartmentForm, Apartment> apartmentConverter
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
        Set<ApartmentForm> apartmentForms = apartments.stream()
                .map(apartmentConverter::convertEntity)
                .collect(Collectors.toSet());
        if (apartments.isEmpty()) {
            model.addAttribute("warningMessage", dashboardType.getEmptyApartmentsMessage());
        } else {
            model.addAttribute("apartments", apartmentForms);
        }
        return "apartmentsDashboard";
    }

    @GetMapping("/add")
    public String beginAdd(Model model) {
        model.addAttribute("title", "Create Apartment");
        model.addAttribute("urlAction", "add");
        model.addAttribute("textButton", "Create");
        model.addAttribute("addressForm", new AddressForm());
        return "apartmentForm";
    }

    @PostMapping("/add")
    public String commitAdd(
            @ModelAttribute AddressForm addressForm,
            @AuthenticationPrincipal User user
    ) {
        Address address = addressConverter.convertForm(addressForm);
        apartmentService.save(address, user);
        return "redirect:/apartments?type=" + ApartmentDashboardType.MANAGED.name();
    }

    @GetMapping("/{id}/edit")
    public String beginEdit(
            @PathVariable Long id,
            Model model
    ) {
        AddressForm addressForm = addressConverter.convertEntity(apartmentService.get(id).getAddress());
        model.addAttribute("title", "Edit Apartment");
        model.addAttribute("urlAction", id + "/edit");
        model.addAttribute("textButton", "Save");
        model.addAttribute("addressForm", addressForm);
        return "apartmentForm";
    }

    @PostMapping("/{id}/edit")
    public String commitEdit(
            @PathVariable Long id,
            @ModelAttribute AddressForm addressForm,
            @AuthenticationPrincipal User user
    ) {
        Address address = addressConverter.convertForm(addressForm);
        apartmentService.save(id, address, user);
        return "redirect:/apartments?type=" + ApartmentDashboardType.MANAGED.name();
    }

    @GetMapping("/{id}/delete")
    public String commitDelete(@PathVariable Long id) {
        apartmentService.delete(id);
        return "redirect:/apartments?type=" + ApartmentDashboardType.MANAGED.name();
    }
}
