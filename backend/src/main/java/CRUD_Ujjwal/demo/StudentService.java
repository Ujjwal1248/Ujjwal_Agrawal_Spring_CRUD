package CRUD_Ujjwal.demo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository_UJJWAL_AGRAWAL_111;

    public StudentService(StudentRepository studentRepository_UJJWAL_AGRAWAL_111) {
        this.studentRepository_UJJWAL_AGRAWAL_111 = studentRepository_UJJWAL_AGRAWAL_111;
    }

    public void createStudent(Student student_UJJWAL_AGRAWAL_111) {
        studentRepository_UJJWAL_AGRAWAL_111.save(student_UJJWAL_AGRAWAL_111);
    }

    public List<Student> getAllStudents() {
        return studentRepository_UJJWAL_AGRAWAL_111.findAll();
    }

    public Student getStudentById(Integer id_UJJWAL_AGRAWAL_111) {
        return studentRepository_UJJWAL_AGRAWAL_111.findById(id_UJJWAL_AGRAWAL_111);
    }

    public void updateStudent(Integer id_UJJWAL_AGRAWAL_111, Student student_UJJWAL_AGRAWAL_111) {
        studentRepository_UJJWAL_AGRAWAL_111.update(id_UJJWAL_AGRAWAL_111, student_UJJWAL_AGRAWAL_111);
    }

    public void deleteStudent(Integer id_UJJWAL_AGRAWAL_111) {
        studentRepository_UJJWAL_AGRAWAL_111.deleteById(id_UJJWAL_AGRAWAL_111);
    }
}
