package CRUD_Ujjwal.demo;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    private final StudentService studentService_UJJWAL_AGRAWAL_111;

    public StudentController(StudentService studentService_UJJWAL_AGRAWAL_111) {
        this.studentService_UJJWAL_AGRAWAL_111 = studentService_UJJWAL_AGRAWAL_111;
    }

    @PostMapping
    public void createStudent(@RequestBody Student student_UJJWAL_AGRAWAL_111) {
        studentService_UJJWAL_AGRAWAL_111.createStudent(student_UJJWAL_AGRAWAL_111);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService_UJJWAL_AGRAWAL_111.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable("id") Integer id_UJJWAL_AGRAWAL_111) {
        return studentService_UJJWAL_AGRAWAL_111.getStudentById(id_UJJWAL_AGRAWAL_111);
    }

    @PutMapping("/{id}")
    public void updateStudent(@PathVariable("id") Integer id_UJJWAL_AGRAWAL_111, @RequestBody Student student_UJJWAL_AGRAWAL_111) {
        studentService_UJJWAL_AGRAWAL_111.updateStudent(id_UJJWAL_AGRAWAL_111, student_UJJWAL_AGRAWAL_111);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable("id") Integer id_UJJWAL_AGRAWAL_111) {
        studentService_UJJWAL_AGRAWAL_111.deleteStudent(id_UJJWAL_AGRAWAL_111);
    }
}
