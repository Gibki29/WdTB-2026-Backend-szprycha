package pl.wsb.szprycha.intake.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.szprycha.intake.application.RepairOrderService;
import pl.wsb.szprycha.intake.dto.NewRepairOrderRequestDTO;
import pl.wsb.szprycha.intake.dto.RepairOrderResponseDTO;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.wsb.szprycha.intake.dto.StatusChangeRequestDTO;

import java.util.List;

/** Adresy /api/repair-orders: przyjmuje żądanie, woła serwis i oddaje DTO. */
@RestController
@RequestMapping("/api/repair-orders")
public class RepairOrderController {

    private final RepairOrderService service;

    public RepairOrderController(RepairOrderService service) {
        this.service = service;
    }

    // GET /api/repair-orders: lista wszystkich zgłoszeń
    @GetMapping
    public List<RepairOrderResponseDTO> all() {
        return service.all();
    }

    // GET /api/repair-orders/search?phone=...: zgłoszenia klienta o danym telefonie
    @GetMapping("/search")
    public List<RepairOrderResponseDTO> searchByPhone(@RequestParam String phone) {
        return service.searchByPhone(phone);
    }

    // GET /api/repair-orders/1: jedno zgłoszenie, 404 gdy go nie ma
    @GetMapping("/{id}")
    public RepairOrderResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // POST /api/repair-orders: nowe zgłoszenie, odpowiedź 201
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RepairOrderResponseDTO create(@Valid @RequestBody NewRepairOrderRequestDTO request) {
        return service.create(request);
    }

    // PATCH /api/repair-orders/1/status: zmiana statusu, 404 gdy nie ma zgłoszenia
    @PatchMapping("/{id}/status")
    public RepairOrderResponseDTO changeStatus(@PathVariable Long id,
                                               @Valid @RequestBody StatusChangeRequestDTO request) {
        return service.changeStatus(id, request.getStatus());
    }
}
