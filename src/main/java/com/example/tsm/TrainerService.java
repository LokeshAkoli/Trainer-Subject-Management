package com.example.tsm;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrainerService {
    private final TrainerRepository repo;
    public TrainerService(TrainerRepository repo)
    {
    	this.repo = repo; 
    	}

    public Trainer save(Trainer t)
    {
    	return repo.save(t); 
    	}
    public List<Trainer> all()
    { 
    	return repo.findAll(); 
    	}
    public Trainer byId(Integer id)
    { 
    	return repo.findById(id).orElse(null); 
    	}
    public void delete(Integer id)
    {
    	repo.deleteById(id); 
    	}
    public List<Trainer> bySubjectTitle(String title)
    { 
    	return repo.findDistinctBySubjects_TitleIgnoreCase(title);
    	}
}
