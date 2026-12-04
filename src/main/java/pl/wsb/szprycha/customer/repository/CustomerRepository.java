package pl.wsb.szprycha.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.szprycha.customer.entity.Customer;
import pl.wsb.szprycha.intake.entity.RepairStatus;

import java.util.List;

/**
 * Repozytorium klientów serwisu.
 * P2: zapytanie JPQL z join przez relację {@code RepairOrder.customer}: szukamy klientów,
 * a warunek dotyczy ich zgłoszeń, więc nie da się tego zapisać samą nazwą metody.
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // P2: klienci, którzy mają co najmniej jedno zgłoszenie w podanym statusie (np. READY); każdy klient raz
    @Query("""
            select distinct c
            from RepairOrder r join r.customer c
            where r.status = :status
            """)
    List<Customer> customersWithOrderInStatus(@Param("status") RepairStatus status);
}
