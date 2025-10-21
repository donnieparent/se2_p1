package p466.student_scheduler.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
   @GetMapping("/")
   public String home() {
      return "redirect:/semesters";
   }
}
