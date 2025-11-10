package School.ManagementSystem.TransferCertificate.entity;
import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "transfer_certificate")
public class TransferCertificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(unique = true, nullable = false)
    private String tcNumber;


    private LocalDate dateOfIssue;
    private String classFrom;
    private String classTo;
    private String academicSession;
    private LocalDate lastDateAttended;
    private String reasonForLeaving;
    private String descipline;
    private String remarks;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;



    public TransferCertificate() {}


    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getTcNumber() { return tcNumber; }
    public void setTcNumber(String tcNumber) { this.tcNumber = tcNumber; }


    public LocalDate getDateOfIssue() { return dateOfIssue; }
    public void setDateOfIssue(LocalDate dateOfIssue) { this.dateOfIssue = dateOfIssue; }


    public String getClassFrom() { return classFrom; }
    public void setClassFrom(String classFrom) { this.classFrom = classFrom; }


    public String getClassTo() { return classTo; }
    public void setClassTo(String classTo) { this.classTo = classTo; }


    public String getAcademicSession() { return academicSession; }
    public void setAcademicSession(String academicSession) { this.academicSession = academicSession; }


    public LocalDate getLastDateAttended() { return lastDateAttended; }
    public void setLastDateAttended(LocalDate lastDateAttended) { this.lastDateAttended = lastDateAttended; }


    public String getReasonForLeaving() { return reasonForLeaving; }
    public void setReasonForLeaving(String reasonForLeaving) { this.reasonForLeaving = reasonForLeaving; }


    public String getDescipline() { return descipline; }
    public void setDescipline(String descipline) { this.descipline = descipline; }


    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }


    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }


}