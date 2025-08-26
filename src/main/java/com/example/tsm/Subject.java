package com.example.tsm;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.*;

@Entity
public class Subject {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "trainer_id")
    private Trainer trainer;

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
    public Trainer getTrainer() 
    { 
    	return trainer; 
    	}
    public void setTrainer(Trainer trainer)
    {
    	this.trainer = trainer; 
    	
    }
}
