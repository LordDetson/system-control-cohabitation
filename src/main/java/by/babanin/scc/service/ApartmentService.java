package by.babanin.scc.service;

import by.babanin.scc.domain.Address;
import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.User;
import by.babanin.scc.repository.AddressRepository;
import by.babanin.scc.repository.ApartmentRepository;
import org.hibernate.ObjectNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Set;

@Service
public class ApartmentService {

    private final ApartmentRepository apartmentRepository;
    private final AddressRepository addressRepository;

    public ApartmentService(ApartmentRepository apartmentRepository, AddressRepository addressRepository) {
        this.apartmentRepository = apartmentRepository;
        this.addressRepository = addressRepository;
    }

    public void add(Address address, User manager) {
        save(null, address, Collections.singleton(manager), Collections.emptySet());
    }

    public void save(Long apartmentId, Address address, Set<User> managers, Set<User> cohabitants) {
        Apartment apartment = Apartment.builder()
                .id(apartmentId)
                .address(address)
                .managers(managers)
                .cohabitants(cohabitants)
                .build();
        apartmentRepository.save(apartment);
    }

    public void save(Apartment apartment) {
        apartmentRepository.save(apartment);
    }

    public void updateAddress(Long apartmentId, Address address) {
        Apartment apartment = get(apartmentId);
        address.setId(apartment.getAddress().getId());
        addressRepository.save(address);
    }

    public Set<Apartment> getAllByManager(User manager) {
        return getAllByManagers(Collections.singleton(manager));
    }

    public Set<Apartment> getAllByManagers(Set<User> managers) {
        return apartmentRepository.findAllByManagersIn(managers);
    }

    public Set<Apartment> getAllByCohabitant(User cohabitant) {
        return getAllByCohabitants(Collections.singleton(cohabitant));
    }

    public Set<Apartment> getAllByCohabitants(Set<User> cohabitants) {
        return apartmentRepository.findAllByCohabitantsIn(cohabitants);
    }

    public Apartment get(Long id) {
        return apartmentRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException(id, Apartment.class.getSimpleName()));
    }

    public Set<Apartment> getApartmentsByDashboardType(User user, ApartmentDashboardType dashboardType) {
        Set<Apartment> apartments = Collections.emptySet();
        switch (dashboardType) {
        case NORMAL:
            return getAllByCohabitant(user);
        case MANAGED:
            return getAllByManager(user);
        default:
            assert false : dashboardType + " isn't support";
        }
        return apartments;
    }

    public void delete(Long id) {
        Apartment apartment = get(id);
        apartmentRepository.delete(apartment);
    }
}
