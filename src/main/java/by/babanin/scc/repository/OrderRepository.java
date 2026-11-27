package by.babanin.scc.repository;

import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    Page<Order> findByApartment(Apartment apartment, Pageable pageable);
}
