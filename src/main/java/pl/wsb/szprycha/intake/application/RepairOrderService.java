package pl.wsb.szprycha.intake.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.szprycha.customer.entity.Customer;
import pl.wsb.szprycha.customer.repository.CustomerRepository;
import pl.wsb.szprycha.intake.dto.NewRepairOrderRequestDTO;
import pl.wsb.szprycha.intake.dto.RepairOrderResponseDTO;
import pl.wsb.szprycha.intake.entity.BikeInfo;
import pl.wsb.szprycha.intake.entity.RepairOrder;
import pl.wsb.szprycha.intake.entity.RepairStatus;
import pl.wsb.szprycha.intake.repository.RepairOrderRepository;

import java.time.LocalDateTime;
import java.util.List;

/** Zgłoszenia napraw: decyzje i mapowanie encji na DTO. Domyślnie metody tylko czytają z bazy. */
@Service
@Transactional(readOnly = true)
public class RepairOrderService {

    private final RepairOrderRepository repairOrders;
    private final CustomerRepository customers;

    public RepairOrderService(RepairOrderRepository repairOrders, CustomerRepository customers) {
        this.repairOrders = repairOrders;
        this.customers = customers;
    }

    public List<RepairOrderResponseDTO> all() {
        return repairOrders.findAll().stream().map(RepairOrderResponseDTO::from).toList();
    }

    public RepairOrderResponseDTO byId(Long id) {
        return RepairOrderResponseDTO.from(find(id));
    }

    public List<RepairOrderResponseDTO> searchByPhone(String phone) {
        return repairOrders.findByCustomer_Phone(phone).stream().map(RepairOrderResponseDTO::from).toList();
    }

    // zmiana statusu zgłoszenia; zapis dzieje się przy zakończeniu transakcji (dirty checking)
    @Transactional
    public RepairOrderResponseDTO changeStatus(Long id, RepairStatus status) {
        RepairOrder order = find(id);
        order.changeStatus(status);
        return RepairOrderResponseDTO.from(order);
    }

    // nowe zgłoszenie ma zawsze status RECEIVED i nie ma wyceny (wycena powstaje po diagnozie)
    @Transactional
    public RepairOrderResponseDTO create(NewRepairOrderRequestDTO request) {
        Customer customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));
        BikeInfo bike = new BikeInfo(request.getBikeBrand(), request.getBikeModel(), request.getFrameNumber());
        RepairOrder order = new RepairOrder(customer, request.getProblemDescription(),
                RepairStatus.RECEIVED, LocalDateTime.now(), null, bike);
        return RepairOrderResponseDTO.from(repairOrders.save(order));
    }

    // pomocnicza: encja do użytku wewnątrz serwisu, brak zgłoszenia kończy się kodem 404
    private RepairOrder find(Long id) {
        return repairOrders.findById(id).orElseThrow(() -> new RepairOrderNotFoundException(id));
    }
}
