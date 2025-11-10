package School.ManagementSystem.TransferCertificate.DTO;

import java.time.LocalDate;

public class TransferCertificateResponseDTO {
    private String tcNumber;
    private LocalDate dateOfIssue;
    private StudentSummary student;
    private String admissionNumber;
    private String classFrom;
    private String classTo;
    private String academicSession;
    private LocalDate lastDateAttended;
    private String reasonForLeaving;
    private String descipline;
    private String remarks;
    private GuardianSummary guardian;



    public TransferCertificateResponseDTO() {
    }

    public String getTcNumber() {
        return tcNumber;
    }

    public void setTcNumber(String tcNumber) {
        this.tcNumber = tcNumber;
    }

    public LocalDate getDateOfIssue() {
        return dateOfIssue;
    }

    public void setDateOfIssue(LocalDate dateOfIssue) {
        this.dateOfIssue = dateOfIssue;
    }

    public StudentSummary getStudent() {
        return student;
    }

    public void setStudent(StudentSummary student) {
        this.student = student;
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

    public GuardianSummary getGuardian() {
        return guardian;
    }

    public void setGuardian(GuardianSummary guardian) {
        this.guardian = guardian;
    }





    // nested DTOs
    public static class StudentSummary {
        private String firstName;
        private String middleName;
        private String lastName;
        private LocalDate admissionDate;

        private LocalDate dateOfBirth;
        private String dues;

        public String getMiddleName() {
            return middleName;
        }

        public void setMiddleName(String middleName) {
            this.middleName = middleName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public LocalDate getDateOfBirth() {
            return dateOfBirth;
        }

        public void setDateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
        }

        public StudentSummary() {}

        public String getDues() {
            return dues;
        }

        public void setDues(String dues) {
            this.dues = dues;
        }

        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        public LocalDate getAdmissionDate() { return admissionDate; }
        public void setAdmissionDate(LocalDate admissionDate) { this.admissionDate = admissionDate; }
    }


    public static class GuardianSummary {
        private String name;
        private String contactNumber;


        public GuardianSummary() {}
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getContactNumber() { return contactNumber; }
        public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    }

    public String getAdmissionNumber() {
        return admissionNumber;
    }

    public void setAdmissionNumber(String admissionNumber) {
        this.admissionNumber = admissionNumber;
    }
}

