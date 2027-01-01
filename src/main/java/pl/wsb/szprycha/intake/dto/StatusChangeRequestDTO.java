package pl.wsb.szprycha.intake.dto;

import jakarta.validation.constraints.NotNull;
import pl.wsb.szprycha.intake.entity.RepairStatus;

/** Nowy status zgłoszenia przysłany przez klienta API. */
public class StatusChangeRequestDTO {

    @NotNull
    private RepairStatus status;

    public RepairStatus getStatus() {
        return status;
    }

    public void setStatus(RepairStatus status) {
        this.status = status;
    }
}