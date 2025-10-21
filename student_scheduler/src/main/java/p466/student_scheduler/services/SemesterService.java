package p466.student_scheduler.services;

import org.springframework.stereotype.Service;
import p466.student_scheduler.data.SemesterRepository;
import p466.student_scheduler.model.Semester;

import java.util.List;
import java.util.Optional;

@Service
public class SemesterService {
   private final SemesterRepository semesterRepository;

   public SemesterService(SemesterRepository semesterRepository) {
      this.semesterRepository = semesterRepository;
   }

   public List<Semester> findAll() {
      return semesterRepository.findAll();
   }

   public Semester findById(Long id) {
      Optional<Semester> result = semesterRepository.findById(id);
      return result.orElse(null);
   }

   public Semester findCurrentSemester() {
      return semesterRepository.findTopByOrderByStartDateDesc();
   }
}
