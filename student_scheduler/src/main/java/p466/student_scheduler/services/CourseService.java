// src/main/java/p466/student_scheduler/service/CourseService.java
package p466.student_scheduler.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import p466.student_scheduler.data.SectionRepository;
import p466.student_scheduler.model.Section;
import p466.student_scheduler.data.CourseListItem;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CourseService {
   private final SectionRepository sectionRepository;

   public CourseService(SectionRepository sectionRepository) {
      this.sectionRepository = sectionRepository;
   }

   public List<CourseListItem> findAllBySemesterId(Long semesterId) {
      return sectionRepository.listCoursesForSemester(semesterId);
   }

   public List<Section> findSectionsForCourseInSemester(Long courseId, Long semesterId) {
      return sectionRepository.findByCourse_IdAndSemester_Id(courseId, semesterId);
   }

   public long countSectionsForCourseInSemester(Long courseId, Long semesterId) {
      return sectionRepository.countByCourse_IdAndSemester_Id(courseId, semesterId);
   }
}
