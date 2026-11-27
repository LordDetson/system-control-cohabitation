package by.babanin.scc.service;

import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.User;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class CohabitantService {

    private final UserService userService;
    private final ApartmentService apartmentService;

    public CohabitantService(UserService userService, ApartmentService apartmentService) {
        this.userService = userService;
        this.apartmentService = apartmentService;
    }

    public Apartment getApartmentWithCohabitants(Long id) {
        Apartment apartment = apartmentService.get(id);
        return getApartmentWithCohabitants(apartment);
    }

    public Apartment getApartmentWithCohabitants(Apartment apartment) {
        Set<User> cohabitants = userService.getCohabitantsByApartment(apartment);
        apartment.setCohabitants(cohabitants);
        return apartment;
    }

    public void addCohabitantToApartment(Long userId, Long apartmentId) {
        Apartment apartmentWithCohabitants = getApartmentWithCohabitants(apartmentId);
        User cohabitant = userService.get(userId);
        apartmentWithCohabitants.getCohabitants().add(cohabitant);
        apartmentService.save(apartmentWithCohabitants);
    }

    public void deleteCohabitantFromApartment(Long userId, Long apartmentId) {
        Apartment apartmentWithCohabitants = getApartmentWithCohabitants(apartmentId);
        User cohabitant = userService.get(userId);
        apartmentWithCohabitants.getCohabitants().remove(cohabitant);
        apartmentService.save(apartmentWithCohabitants);
    }
}
