package com.example.tsm;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TrainerController {
    private final TrainerService service;
    public TrainerController(TrainerService service)
    { 
    	this.service = service;
    	}

    // HTML forms 
    @PostMapping("/trainer")
    public String addTrainer(@RequestParam String name, @RequestParam String email)
    {
        Trainer t = new Trainer(); t.setName(name); t.setEmail(email);
        service.save(t);
        return "redirect:/";
    }

    @PostMapping("/trainer/delete")
    public String deleteTrainer(@RequestParam Integer id)
    {
        service.delete(id);
        return "redirect:/";
    }

    // REST-style endpoints per problem statement
    @GetMapping("/trainer")
    @ResponseBody
    public List<Trainer> list()
    { 
    	return service.all();
    	}

    @GetMapping("/trainer/{id}")
    @ResponseBody
    public ResponseEntity<Trainer> byId(@PathVariable Integer id)
    {
        Trainer t = service.byId(id);
        return (t==null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(t);
    }

    @GetMapping("/trainer/{subject}/topic")
    @ResponseBody
    public List<Trainer> bySubject(@PathVariable String subject)
    {
        return service.bySubjectTitle(subject);
    }

    @DeleteMapping("/trainer")
    @ResponseBody
    public ResponseEntity<Void> delete(@RequestParam Integer id)
    {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
