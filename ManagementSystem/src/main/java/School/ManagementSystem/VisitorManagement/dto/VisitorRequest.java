package School.ManagementSystem.VisitorManagement.dto;

import School.ManagementSystem.Enums.RequestStatus;
import School.ManagementSystem.Validation.OnCreate;
import School.ManagementSystem.Validation.OnUpdate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDateTime;

public class VisitorRequest {

    @NotBlank(message = "Visitor name is required", groups = OnCreate.class)
    private String visitorName;

    @NotBlank(message = "Contact number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Contact number must be exactly 10 digits", groups = {OnCreate.class, OnUpdate.class})
    private String contactNumber;

    private String purposeOfVisit;
    private String personToMeet;

    @NotNull(message = "Check-in date is required" , groups = OnCreate.class)
    private LocalDateTime checkInDate;

    private LocalDateTime checkOutDate;

    private String idProof;

    private RequestStatus status;

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public @NotBlank(message = "Visitor name is required") String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(@NotBlank(message = "Visitor name is required") String visitorName) {
        this.visitorName = visitorName;
    }

    public @NotBlank(message = "Contact number is required") String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(@NotBlank(message = "Contact number is required") String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getPurposeOfVisit() {
        return purposeOfVisit;
    }

    public void setPurposeOfVisit(String purposeOfVisit) {
        this.purposeOfVisit = purposeOfVisit;
    }

    public String getPersonToMeet() {
        return personToMeet;
    }

    public void setPersonToMeet(String personToMeet) {
        this.personToMeet = personToMeet;
    }

    public @NotNull(message = "Check-in date is required") LocalDateTime getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(@NotNull(message = "Check-in date is required") LocalDateTime checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDateTime getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDateTime checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public String getIdProof() {
        return idProof;
    }

    public void setIdProof(String idProof) {
        this.idProof = idProof;
    }


}
