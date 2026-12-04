package pl.wsb.szprycha.repair.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.szprycha.repair.entity.RepairTask;
import pl.wsb.szprycha.repair.entity.ServiceCategory;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1RepairTaskRepositoryTest {

    @Autowired
    private RepairTaskRepository repairTasks;

    @Test
    @DisplayName("P1 Jakie zadania naprawcze dotyczą usług z podanej kategorii (np. BRAKES)? Od najwyższej ceny.")
    void p1TasksOfCategoryByPriceDesc() {
        List<RepairTask> found = repairTasks.findByServiceItem_CategoryOrderByPriceDesc(ServiceCategory.BRAKES);

        // w data.sql są dwa zadania hamulcowe (oba w zgłoszeniu Marka):
        // odpowietrzenie hamulców 90.00 i regulacja hamulców 40.00
        assertThat(found).hasSize(2);
        assertThat(found).extracting(RepairTask::getPrice)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(new BigDecimal("90.00"), new BigDecimal("40.00"));
    }
}
