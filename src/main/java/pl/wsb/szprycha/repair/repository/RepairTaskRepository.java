package pl.wsb.szprycha.repair.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.szprycha.repair.entity.RepairTask;
import pl.wsb.szprycha.repair.entity.ServiceCategory;

import java.util.List;

/**
 * Repozytorium zadań naprawczych (usług wpisanych do zgłoszeń).
 * P1: zapytanie z samej nazwy metody, przechodzi przez relację {@code RepairTask.serviceItem}
 * do kolumny {@code service_item.category}.
 */
public interface RepairTaskRepository extends JpaRepository<RepairTask, Long> {

    // P1: zadania z usług danej kategorii (np. BRAKES), od najwyższej ceny
    List<RepairTask> findByServiceItem_CategoryOrderByPriceDesc(ServiceCategory category);
}
