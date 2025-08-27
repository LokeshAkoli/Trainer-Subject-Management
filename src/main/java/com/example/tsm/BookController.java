package com.example.tsm;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Controller
public class BookController {
    private final BookService service;
    public BookController(BookService s)
    {
    	this.service = s;
    	}

    // HTML form
    @PostMapping("/book")
    public String addBook(@RequestParam String title,
                          @RequestParam String author,
                          @RequestParam String price,
                          @RequestParam(required=false) Integer trainerId)
    {
        BigDecimal p;
        try
        { 
        	p = new BigDecimal(price); 
        } 
        catch (Exception e)
        {
        	p = BigDecimal.ZERO;
        	}
        service.save(title, author, p, trainerId);
        return "redirect:/";
    }

    @PostMapping("/book/delete")
    public String delete(@RequestParam Integer id)
    {
        service.delete(id);
        return "redirect:/";
    }
}
