package com.example.tsm;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final TrainerService trainerService;
    private final SubjectService subjectService;
    private final BookService bookService;

    public HomeController(TrainerService t, SubjectService s, BookService b)
    {
        this.trainerService = t; this.subjectService = s; this.bookService = b;
    }

    @GetMapping({"/","/home"})
    public String home(Model model)
    {
        model.addAttribute("trainers", trainerService.all());
        model.addAttribute("subjects", subjectService.all());
        model.addAttribute("books", bookService.all());
        return "index";
    }
}
