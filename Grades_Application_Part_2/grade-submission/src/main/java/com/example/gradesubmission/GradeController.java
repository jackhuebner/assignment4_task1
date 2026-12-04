package com.example.gradesubmission;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GradeController {

    List<Grade> studentGrades = Arrays.asList(
        new Grade("Jack Huebner", "Software Engineering", "B+"),
        new Grade("Caden Villareal", "Software Engineering", "A"),
        new Grade("Tim Guthrie", "Video/Photography", "A+"),
        new Grade("Catheine Baker", "Algorithms", "A+"),
        new Grade("Steven Fernandes", "Machine Learning", "A++++")
    );

    @GetMapping("/grades")
    public String getGrades(Model model) {
        model.addAttribute("grades", studentGrades);
        return "grades";
    }
}
