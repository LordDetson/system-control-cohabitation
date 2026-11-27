package by.babanin.scc.repository;

import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    Set<User> findByApartments(Apartment apartment);

    Page<User> findByApartments(Apartment apartment, Pageable pageable);

    Page<User> findByUsernameContainsOrEmailContains(String username, String email, Pageable pageable);
}
