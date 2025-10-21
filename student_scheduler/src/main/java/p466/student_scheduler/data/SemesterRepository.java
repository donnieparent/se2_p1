package p466.student_scheduler.data;

import org.springframework.data.jpa.repository.JpaRepository;
import p466.student_scheduler.model.Semester;

public interface SemesterRepository extends JpaRepository<Semester, Long> {
   Semester findTopByOrderByStartDateDesc();
}
