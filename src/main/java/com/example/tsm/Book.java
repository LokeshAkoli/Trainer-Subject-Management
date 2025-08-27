package com.example.tsm;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;
    private String author;
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private Trainer trainer; // optional link

    public Integer getId()
    {
    	return id;
    	}
    public void setId(Integer id)
    {
    	this.id = id; 
    	}
    public String getTitle()
    { 
    	return title; 
    	}
    public void setTitle(String title)
    { 
    	this.title = title; 
    	}
    public String getAuthor()
    { 
    	return author; 
    	}
    public void setAuthor(String author) 
    { 
    	this.author = author;
    	}
    public BigDecimal getPrice()
    { 
    	return price; 
    	}
    public void setPrice(BigDecimal price)
    { 
    	this.price = price;
    	}
    public Trainer getTrainer() 
    { 
    	return trainer; 
    	}
    public void setTrainer(Trainer trainer) 
    { 
    	this.trainer = trainer;
    	}
}
