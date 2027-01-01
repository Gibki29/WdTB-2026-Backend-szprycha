package pl.wsb.szprycha.inventory.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.szprycha.inventory.dto.PartUsageResponseDTO;
import pl.wsb.szprycha.inventory.repository.UsedPartRepository;

import java.util.List;

/** Raport zużycia części (pytanie P3), tylko do odczytu. */
@Service
@Transactional(readOnly = true)
public class PartUsageService {

    private final UsedPartRepository usedParts;

    public PartUsageService(UsedPartRepository usedParts) {
        this.usedParts = usedParts;
    }

    // kolejność (od najczęściej zużywanych) ustala zapytanie w repozytorium
    public List<PartUsageResponseDTO> mostUsed() {
        return usedParts.mostUsedParts().stream().map(PartUsageResponseDTO::from).toList();
    }
}
