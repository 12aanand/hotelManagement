package School.ManagementSystem.TransferCertificate.service;

import School.ManagementSystem.TransferCertificate.DTO.TransferCertificateCreateDTO;
import School.ManagementSystem.TransferCertificate.DTO.TransferCertificateResponseDTO;
import School.ManagementSystem.TransferCertificate.entity.ParentEntity;
import School.ManagementSystem.TransferCertificate.entity.Student;
import School.ManagementSystem.TransferCertificate.entity.TransferCertificate;
import School.ManagementSystem.TransferCertificate.repository.StudentRepo;
import School.ManagementSystem.TransferCertificate.repository.TransferCertificateRepo;
import School.ManagementSystem.exceptionHandling.DuplicateFieldException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class TransferCertificateService {

    @Autowired
    private TransferCertificateRepo tcRepo;

    @Autowired
    private StudentRepo studentRepo;

    @Transactional
    public TransferCertificateResponseDTO create(TransferCertificateCreateDTO dto) {
        Student student = studentRepo.findByAdmissionNumber(dto.getAdmissionNumber())
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + dto.getAdmissionNumber()));



        TransferCertificate tc = new TransferCertificate();

        tc.setClassFrom(dto.getClassFrom());
        tc.setClassTo(dto.getClassTo());
        tc.setAcademicSession(dto.getAcademicSession());
        tc.setLastDateAttended(dto.getLastDateAttended());
        tc.setReasonForLeaving(dto.getReasonForLeaving());
        tc.setDescipline(dto.getDescipline());
        tc.setRemarks(dto.getRemarks());
        tc.setStudent(student);

        // 1️⃣ Generate TC Number Format: SCH-[YEAR]-[SEQUENCE]
        String prefix = "SCH";
        String year = String.valueOf(LocalDate.now().getYear());

        // You can count how many already exist this year to make a running number
        long count = tcRepo.count() + 1;
        String formattedCount = String.format("%07d", count); // pad to 7 digits

        String tcNumber = prefix + "-" + year + "-" + formattedCount;

        // 2️⃣ Set auto values
        tc.setTcNumber(tcNumber);
        tc.setDateOfIssue(LocalDate.now());

        TransferCertificate saved = tcRepo.save(tc);
        return toResponseDTO(saved);
    }

    private TransferCertificateResponseDTO toResponseDTO(TransferCertificate tc) {
        Student s = tc.getStudent();
        ParentEntity p = s.getParent();


        TransferCertificateResponseDTO dto = new TransferCertificateResponseDTO();
        dto.setTcNumber(tc.getTcNumber());
        dto.setDateOfIssue(tc.getDateOfIssue());


        TransferCertificateResponseDTO.StudentSummary ss = new TransferCertificateResponseDTO.StudentSummary();
        ss.setFirstName(s.getFirstName());
        ss.setMiddleName(s.getMiddleName());
        ss.setLastName(s.getLastName());
        ss.setDateOfBirth(s.getDateOfBirth());
        ss.setAdmissionDate(s.getAdmissionDate());
        ss.setDues(s.getDues());
        dto.setStudent(ss);
        dto.setAdmissionNumber(s.getAdmissionNumber());

        dto.setTcNumber(tc.getTcNumber());
        dto.setDateOfIssue(tc.getDateOfIssue());
        dto.setClassFrom(tc.getClassFrom());
        dto.setClassTo(tc.getClassTo());
        dto.setAcademicSession(tc.getAcademicSession());
        dto.setLastDateAttended(tc.getLastDateAttended());
        dto.setReasonForLeaving(tc.getReasonForLeaving());
        dto.setDescipline(tc.getDescipline());
        dto.setRemarks(tc.getRemarks());


        if (p != null) {
            TransferCertificateResponseDTO.GuardianSummary gs = new TransferCertificateResponseDTO.GuardianSummary();
            gs.setName(p.getName());
            gs.setContactNumber(p.getContactNumber());
            dto.setGuardian(gs);
        }




        return dto;
    }

}
