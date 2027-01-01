package pl.wsb.szprycha.inventory.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.szprycha.inventory.application.PartUsageService;
import pl.wsb.szprycha.inventory.dto.PartUsageResponseDTO;

import java.util.List;

/** Adresy /api/parts: raport zużycia części zamiennych. */
@RestController
@RequestMapping("/api/parts")
public class PartUsageController {

    private final PartUsageService service;

    public PartUsageController(PartUsageService service) {
        this.service = service;
    }

    // GET /api/parts/usage: które części zużywamy najczęściej
    @GetMapping("/usage")
    public List<PartUsageResponseDTO> usage() {
        return service.mostUsed();
    }
}
