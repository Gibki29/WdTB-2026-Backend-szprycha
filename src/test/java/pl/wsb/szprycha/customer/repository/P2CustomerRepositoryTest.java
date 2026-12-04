package pl.wsb.szprycha.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.szprycha.customer.entity.Customer;
import pl.wsb.szprycha.intake.entity.RepairStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Którzy klienci mają co najmniej jedno zlecenie naprawy o podanym statusie (np. READY)? Każdy klient tylko raz.")
    void p2CustomersWithOrderInStatus() {
        List<Customer> found = customers.customersWithOrderInStatus(RepairStatus.READY);

        // w data.sql zgłoszenie READY ma tylko Agnieszka Kamińska, p2.sql dodaje jej drugie zgłoszenie READY;
        // mimo dwóch pasujących zgłoszeń Agnieszka ma być w wyniku dokładnie raz
        assertThat(found).extracting(Customer::getFullName)
                .containsExactly("Agnieszka Kamińska");
    }
}
