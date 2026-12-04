package pl.wsb.szprycha.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.szprycha.inventory.entity.UsedPart;

import java.util.List;

/**
 * Repozytorium części użytych w naprawach.
 * P3: zestawienie GROUP BY po nazwie części, wynik jako projekcja {@link PartUsage}, a nie encja.
 */
public interface UsedPartRepository extends JpaRepository<UsedPart, Long> {

    // P3: które części zużywamy najczęściej: nazwa, liczba zleceń, łączna liczba sztuk, od największej liczby sztuk
    // count(u) = liczba zleceń, bo para (zlecenie, część) jest unikalna; p.name przy remisie ustala stałą kolejność
    @Query("""
            select p.name as partName, count(u) as orders, sum(u.quantity) as pieces
            from UsedPart u join u.sparePart p
            group by p.name
            order by sum(u.quantity) desc, p.name
            """)
    List<PartUsage> mostUsedParts();
}
