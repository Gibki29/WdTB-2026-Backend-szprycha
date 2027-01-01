package pl.wsb.szprycha.intake.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Dane nowego zgłoszenia od klienta API. Limity długości takie jak kolumny w bazie. */
public class NewRepairOrderRequestDTO {

    @NotNull
    private Long customerId;

    @NotBlank @Size(max = 255)
    private String problemDescription;

    @NotBlank @Size(max = 40)
    private String bikeBrand;

    @NotBlank @Size(max = 60)
    private String bikeModel;

    @Size(max = 30)
    private String frameNumber;             // opcjonalny, klient może go nie znać

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public void setProblemDescription(String problemDescription) {
        this.problemDescription = problemDescription;
    }

    public String getBikeBrand() {
        return bikeBrand;
    }

    public void setBikeBrand(String bikeBrand) {
        this.bikeBrand = bikeBrand;
    }

    public String getBikeModel() {
        return bikeModel;
    }

    public void setBikeModel(String bikeModel) {
        this.bikeModel = bikeModel;
    }

    public String getFrameNumber() {
        return frameNumber;
    }

    public void setFrameNumber(String frameNumber) {
        this.frameNumber = frameNumber;
    }
}
