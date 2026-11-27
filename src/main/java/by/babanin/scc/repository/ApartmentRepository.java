package by.babanin.scc.repository;

import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Set;

public interface ApartmentRepository extends JpaRepository<Apartment, Long> {

    Set<Apartment> findAllByManagersIn(Collection<User> managers);

    Set<Apartment> findAllByCohabitantsIn(Collection<User> cohabitants);
}
