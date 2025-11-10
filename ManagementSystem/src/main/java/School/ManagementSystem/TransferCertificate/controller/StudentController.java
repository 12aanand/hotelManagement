package School.ManagementSystem.TransferCertificate.controller;

import School.ManagementSystem.TransferCertificate.entity.Student;
import School.ManagementSystem.TransferCertificate.repository.StudentRepo;
import School.ManagementSystem.TransferCertificate.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepo studentRepo;



    @PostMapping("/parent/{parentId}")
    public Student createStudent(@PathVariable Long parentId, @RequestBody Student student) {
        return studentService.saveStudent(student, parentId);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @DeleteMapping("/deleteAll")
    public void deleteAll(){
        studentRepo.deleteAll();
    }

}
