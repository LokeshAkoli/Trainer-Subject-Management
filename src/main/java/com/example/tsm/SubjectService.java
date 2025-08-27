package com.example.tsm;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubjectService {
    private final SubjectRepository repo;
    private final TrainerRepository trainerRepo;
    public SubjectService(SubjectRepository repo, TrainerRepository trainerRepo)
    {
        this.repo = repo; this.trainerRepo = trainerRepo;
    }

    public Subject save(Integer trainerId, String title)
    {
        Subject s = new Subject();
        s.setTitle(title);
        if(trainerId != null)
        {
            trainerRepo.findById(trainerId).ifPresent(s::setTrainer);
        }
        return repo.save(s);
    }
    public List<Subject> all()
    { 
    	return repo.findAll();
    	}
    public List<Subject> byTrainer(Integer trainerId)
    { 
    	return repo.findByTrainer_Id(trainerId); 
    
    }
   
}
