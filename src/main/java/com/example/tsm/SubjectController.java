package com.example.tsm;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class SubjectController {
    private final SubjectService service;
    public SubjectController(SubjectService s){ this.service = s; }

    // HTML form
    @PostMapping("/subject")
    public String addSubject(@RequestParam String title, @RequestParam(required=false) Integer trainerId)
    {
        service.save(trainerId, title);
        return "redirect:/";
    }

    // REST endpoints
    @GetMapping("/subject")
    @ResponseBody
    public List<Subject> list()
    {
    	return service.all(); 
    	}

    // /subject/{id} -> list of subjects for trainer id
    @GetMapping("/subject/{id}")
    @ResponseBody
    public List<Subject> byTrainer(@PathVariable Integer id)
    {
    	return service.byTrainer(id); 
    	}
    
}
