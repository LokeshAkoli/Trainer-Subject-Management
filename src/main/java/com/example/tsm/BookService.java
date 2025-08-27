package com.example.tsm;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class BookService {
    private final BookRepository repo;
    private final TrainerRepository trainerRepo;
    public BookService(BookRepository repo, TrainerRepository trainerRepo)
    {
        this.repo = repo; this.trainerRepo = trainerRepo;
    }

    public Book save(String title, String author, BigDecimal price, Integer trainerId)
    {
        Book b = new Book();
        b.setTitle(title);
        b.setAuthor(author);
        b.setPrice(price);
        if(trainerId != null)
        {
            trainerRepo.findById(trainerId).ifPresent(b::setTrainer);
        }
        return repo.save(b);
    }
    public List<Book> all()
    {
    	return repo.findAll(); 
    	}
    public void delete(Integer id)
    { 
    	repo.deleteById(id); 
    	}
}
