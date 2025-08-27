package com.example.tsm;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Trainer {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String email;

    @OneToMany(mappedBy = "trainer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Subject> subjects = new ArrayList<>();

    @OneToMany(mappedBy = "trainer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Book> books = new ArrayList<>();

    public Integer getId()
    { 
    	return id;
    	}
    public void setId(Integer id) 
    {
    	this.id = id; 
    	}
    public String getName()
    {
    	return name; 
    	}
    public void setName(String name) 
    { 
    	this.name = name; 
    	}
    public String getEmail() 
    { 
    	return email;
    	}
    public void setEmail(String email) 
    { 
    	this.email = email; 
    	}
    public List<Subject> getSubjects() 
    { 
    	return subjects; 
    	}
    public void setSubjects(List<Subject> subjects) 
    {
    	this.subjects = subjects; 
    	}
    public List<Book> getBooks() 
    {
    	return books;
    	}
    public void setBooks(List<Book> books)
    { 
    	this.books = books; 
    	}
}
