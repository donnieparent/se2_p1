package p466.student_scheduler.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import p466.student_scheduler.services.SemesterService;

@Controller
public class SemesterController {
    private final SemesterService semesterService;
    public SemesterController(SemesterService semesterService) {
        this.semesterService = semesterService;
    }

    @GetMapping("/semesters")
    public String listSemesters(@RequestParam(value = "selectedSemesterId", required = false) Long selectedSemesterId, Model model) {
        model.addAttribute("semesters", semesterService.findAll());
        model.addAttribute("selectedSemesterId", selectedSemesterId);
        return "semesters"; // templates/semesters.html
    }
}

