package CRUD_Ujjwal.demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbcTemplate_UJJWAL_AGRAWAL_111;

    public StudentRepository(JdbcTemplate jdbcTemplate_UJJWAL_AGRAWAL_111) {
        this.jdbcTemplate_UJJWAL_AGRAWAL_111 = jdbcTemplate_UJJWAL_AGRAWAL_111;
    }

    private final RowMapper<Student> rowMapper_UJJWAL_AGRAWAL_111 = new RowMapper<Student>() {
        @Override
        public Student mapRow(ResultSet rs_UJJWAL_AGRAWAL_111, int rowNum_UJJWAL_AGRAWAL_111) throws SQLException {
            Student student_UJJWAL_AGRAWAL_111 = new Student();
            student_UJJWAL_AGRAWAL_111.setId(rs_UJJWAL_AGRAWAL_111.getInt("id"));
            student_UJJWAL_AGRAWAL_111.setName(rs_UJJWAL_AGRAWAL_111.getString("name"));
            student_UJJWAL_AGRAWAL_111.setEmail(rs_UJJWAL_AGRAWAL_111.getString("email"));
            student_UJJWAL_AGRAWAL_111.setCourse(rs_UJJWAL_AGRAWAL_111.getString("course"));
            return student_UJJWAL_AGRAWAL_111;
        }
    };

    public int save(Student student_UJJWAL_AGRAWAL_111) {
        String sql_UJJWAL_AGRAWAL_111 = "INSERT INTO student (name, email, course) VALUES (?, ?, ?)";
        return jdbcTemplate_UJJWAL_AGRAWAL_111.update(sql_UJJWAL_AGRAWAL_111, student_UJJWAL_AGRAWAL_111.getName(), student_UJJWAL_AGRAWAL_111.getEmail(), student_UJJWAL_AGRAWAL_111.getCourse());
    }

    public List<Student> findAll() {
        String sql_UJJWAL_AGRAWAL_111 = "SELECT * FROM student";
        return jdbcTemplate_UJJWAL_AGRAWAL_111.query(sql_UJJWAL_AGRAWAL_111, rowMapper_UJJWAL_AGRAWAL_111);
    }

    public Student findById(Integer id_UJJWAL_AGRAWAL_111) {
        String sql_UJJWAL_AGRAWAL_111 = "SELECT * FROM student WHERE id = ?";
        List<Student> students_UJJWAL_AGRAWAL_111 = jdbcTemplate_UJJWAL_AGRAWAL_111.query(sql_UJJWAL_AGRAWAL_111, rowMapper_UJJWAL_AGRAWAL_111, id_UJJWAL_AGRAWAL_111);
        if (students_UJJWAL_AGRAWAL_111.isEmpty()) {
            return null;
        }
        return students_UJJWAL_AGRAWAL_111.get(0);
    }

    public int update(Integer id_UJJWAL_AGRAWAL_111, Student student_UJJWAL_AGRAWAL_111) {
        String sql_UJJWAL_AGRAWAL_111 = "UPDATE student SET name = ?, email = ?, course = ? WHERE id = ?";
        return jdbcTemplate_UJJWAL_AGRAWAL_111.update(sql_UJJWAL_AGRAWAL_111, student_UJJWAL_AGRAWAL_111.getName(), student_UJJWAL_AGRAWAL_111.getEmail(), student_UJJWAL_AGRAWAL_111.getCourse(), id_UJJWAL_AGRAWAL_111);
    }

    public int deleteById(Integer id_UJJWAL_AGRAWAL_111) {
        String sql_UJJWAL_AGRAWAL_111 = "DELETE FROM student WHERE id = ?";
        return jdbcTemplate_UJJWAL_AGRAWAL_111.update(sql_UJJWAL_AGRAWAL_111, id_UJJWAL_AGRAWAL_111);
    }
}
