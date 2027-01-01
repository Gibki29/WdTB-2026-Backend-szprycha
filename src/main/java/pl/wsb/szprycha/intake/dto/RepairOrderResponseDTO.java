package pl.wsb.szprycha.intake.dto;

import pl.wsb.szprycha.intake.entity.RepairOrder;
import pl.wsb.szprycha.intake.entity.RepairStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Zgłoszenie naprawy w takiej postaci, w jakiej widzi je klient API. */
public class RepairOrderResponseDTO {

    private final Long id;
    private final String customerName;
    private final String customerPhone;
    private final RepairStatus status;
    private final String problemDescription;
    private final LocalDateTime receivedAt;
    private final BigDecimal estimatedCost;
    private final String bikeBrand;
    private final String bikeModel;

    public RepairOrderResponseDTO(Long id, String customerName, String customerPhone, RepairStatus status,
                                  String problemDescription, LocalDateTime receivedAt, BigDecimal estimatedCost,
                                  String bikeBrand, String bikeModel) {
        this.id = id;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.status = status;
        this.problemDescription = problemDescription;
        this.receivedAt = receivedAt;
        this.estimatedCost = estimatedCost;
        this.bikeBrand = bikeBrand;
        this.bikeModel = bikeModel;
    }

    // mapowanie encja → DTO w jednym miejscu; public, bo woła je serwis z innego pakietu
    public static RepairOrderResponseDTO from(RepairOrder order) {
        return new RepairOrderResponseDTO(
                order.getId(),
                order.getCustomer().getFullName(),
                order.getCustomer().getPhone(),
                order.getStatus(),
                order.getProblemDescription(),
                order.getReceivedAt(),
                order.getEstimatedCost(),
                order.getBike().getBrand(),
                order.getBike().getModel());
    }

    public Long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public RepairStatus getStatus() {
        return status;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public LocalDateTime getReceivedAt() {
        return receivedAt;
    }

    public BigDecimal getEstimatedCost() {
        return estimatedCost;
    }

    public String getBikeBrand() {
        return bikeBrand;
    }

    public String getBikeModel() {
        return bikeModel;
    }
}
