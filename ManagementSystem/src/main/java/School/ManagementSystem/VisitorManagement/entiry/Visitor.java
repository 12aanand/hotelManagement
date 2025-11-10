package School.ManagementSystem.VisitorManagement.entiry;

import java.time.LocalDateTime;

import School.ManagementSystem.Enums.RequestStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "visitors")
public class Visitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "visitor_name", nullable = false)
    private String visitorName;

    @Column(name = "contact_number", nullable = false, length = 15)
    private String contactNumber;

    @Column(name = "purpose_of_visit")
    private String purposeOfVisit;

    @Column(name = "person_to_meet")
    private String personToMeet;

    @Column(name = "check_in_date")
    private LocalDateTime checkInDate;

    @Column(name = "check_out_date")
    private LocalDateTime checkOutDate;

    @Column(name = "id_proof")
    private String idProof;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;  // INCAMPUS or OUTCAMPUS


    public Visitor(Long id, String visitorName, String contactNumber, String purposeOfVisit, String personToMeet, LocalDateTime checkInDate, LocalDateTime checkOutDate, String idProof, RequestStatus status) {
        this.id = id;
        this.visitorName = visitorName;
        this.contactNumber = contactNumber;
        this.purposeOfVisit = purposeOfVisit;
        this.personToMeet = personToMeet;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.idProof = idProof;
        this.status = status;
    }

    public Visitor(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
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

    public LocalDateTime getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDateTime checkInDate) {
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

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }
}
