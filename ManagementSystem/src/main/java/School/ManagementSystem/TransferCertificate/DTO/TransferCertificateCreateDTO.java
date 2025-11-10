package School.ManagementSystem.TransferCertificate.DTO;

import java.time.Instant;
import java.time.LocalDate;

public class TransferCertificateCreateDTO {


    private String  admissionNumber;
    private String classFrom;
    private String classTo;
    private String academicSession;
    private LocalDate lastDateAttended;
    private String reasonForLeaving;
    private String descipline;
    private String remarks;


    public TransferCertificateCreateDTO() {}

    public String getAdmissionNumber() {
        return admissionNumber;
    }

    public void setAdmissionNumber(String admissionNumber) {
        this.admissionNumber = admissionNumber;
    }

    public String getClassFrom() {
        return classFrom;
    }

    public void setClassFrom(String classFrom) {
        this.classFrom = classFrom;
    }

    public String getClassTo() {
        return classTo;
    }

    public void setClassTo(String classTo) {
        this.classTo = classTo;
    }

    public String getAcademicSession() {
        return academicSession;
    }

    public void setAcademicSession(String academicSession) {
        this.academicSession = academicSession;
    }

    public LocalDate getLastDateAttended() {
        return lastDateAttended;
    }

    public void setLastDateAttended(LocalDate lastDateAttended) {
        this.lastDateAttended = lastDateAttended;
    }

    public String getReasonForLeaving() {
        return reasonForLeaving;
    }

    public void setReasonForLeaving(String reasonForLeaving) {
        this.reasonForLeaving = reasonForLeaving;
    }

    public String getDescipline() {
        return descipline;
    }

    public void setDescipline(String descipline) {
        this.descipline = descipline;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

}
