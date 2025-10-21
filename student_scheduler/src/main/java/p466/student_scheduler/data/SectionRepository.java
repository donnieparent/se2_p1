package p466.student_scheduler.data;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import p466.student_scheduler.model.Section;

public interface SectionRepository extends JpaRepository<Section, Long> {
   @Query("""
      select new p466.student_scheduler.data.CourseListItem(c.id, c.code, c.title)
      from Section sec
         join sec.course c
         join sec.semester s
      where s.id = :semesterId
      group by c.id, c.code, c.title
      order by c.code
   """)
   List<CourseListItem> listCoursesForSemester(@Param("semesterId") Long semesterId);
   List<Section> findByCourse_IdAndSemester_Id(Long courseId, Long semesterId);
   long countByCourse_IdAndSemester_Id(Long courseId, Long semesterId);
}
