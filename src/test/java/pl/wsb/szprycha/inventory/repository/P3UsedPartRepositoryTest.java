package pl.wsb.szprycha.inventory.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3UsedPartRepositoryTest {

    @Autowired
    private UsedPartRepository usedParts;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Które części zużywamy najczęściej? Wynik: nazwa części, liczba zleceń, w których ją użyto, łączna liczba sztuk, od największej liczby sztuk.")
    void p3MostUsedParts() {
        List<PartUsage> rows = usedParts.mostUsedParts();

        // data.sql: klocki 1 szt. (zgł. 1), łańcuch 1 szt. (zgł. 2), kaseta 1 szt. (zgł. 2)
        // p3.sql: klocki 2 szt. (zgł. 2) → klocki: 2 zlecenia, 3 sztuki, na pierwszym miejscu
        assertThat(rows).hasSize(3);
        assertThat(rows.get(0).getPartName()).isEqualTo("Klocki hamulcowe żywiczne");
        assertThat(rows.get(0).getOrders()).isEqualTo(2);
        assertThat(rows.get(0).getPieces()).isEqualTo(3L);
    }
}
