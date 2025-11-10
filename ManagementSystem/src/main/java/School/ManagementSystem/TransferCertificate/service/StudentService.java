package School.ManagementSystem.TransferCertificate.service;

import School.ManagementSystem.TransferCertificate.entity.ParentEntity;
import School.ManagementSystem.TransferCertificate.entity.Student;
import School.ManagementSystem.TransferCertificate.repository.ParentEntityRep;
import School.ManagementSystem.TransferCertificate.repository.StudentRepo;
import School.ManagementSystem.exceptionHandling.DuplicateFieldException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepository;

    @Autowired
    private ParentEntityRep parentRepository;

    public Student saveStudent(Student student, Long parentId) {
        ParentEntity parent = parentRepository.findById(parentId)
                .orElseThrow(() -> new RuntimeException("Parent not found with ID: " + parentId));

        if(studentRepository.findByAdmissionNumber(student.getAdmissionNumber()).isPresent()){
            throw new DuplicateFieldException("admission number already exist: " + student.getAdmissionNumber());
        }

        student.setParent(parent);
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }
}
