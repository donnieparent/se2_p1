package p466.student_scheduler.data;
import org.springframework.data.jpa.repository.*;
import p466.student_scheduler.model.Student;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, String> {
  Optional<Student> findByUsername(String username);
}
