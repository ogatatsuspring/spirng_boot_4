package com.example.spring_boot_4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.spring_boot_4.entity.Person;
import com.example.spring_boot_4.repository.PersonRepository;

@Controller
public class PersonController {
  
  private final PersonRepository personRepository;
  
  public PersonController( PersonRepository personRepository ) {
    this.personRepository = personRepository;
  }
  
  @GetMapping( "/abc" )
  public String index( Model model ) {
    model.addAttribute( "title", "Hello page" );
    model.addAttribute( "msg", "This is JPA sample data." );
    Iterable<Person> list = personRepository.findAll();
    model.addAttribute( "data", list );
    return "index";
  }

}
