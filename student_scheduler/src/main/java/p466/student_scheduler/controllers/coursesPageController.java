package p466.student_scheduler.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import p466.student_scheduler.services.CourseService;
import p466.student_scheduler.services.SemesterService;

@Controller
public class coursesPageController {
   private final SemesterService semesterService;
   private final CourseService courseService;

   public coursesPageController(SemesterService semesterService, CourseService courseService) {
      this.semesterService = semesterService;
      this.courseService = courseService;
   }

   @GetMapping("/courses")
   public String courses(@RequestParam("semesterId") Long semesterId, Model model) {
      var semester = semesterService.findById(semesterId);
      if (semester == null) {
         return "redirect:/semesters";
      }
      model.addAttribute("selectedSemester", semester);
      model.addAttribute("selectedSemesterId", semesterId);
      model.addAttribute("courses", courseService.findAllBySemesterId(semesterId));
      return "courses"; // templates/courses.html (courses list view)
   }
}
