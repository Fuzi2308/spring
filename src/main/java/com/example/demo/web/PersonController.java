package com.example.demo.web;

import com.example.demo.model.Person;
import com.example.demo.service.PersonNotFoundException;
import com.example.demo.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/people")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    // lista osób
    @GetMapping
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people-list";
    }

    // pojedyncza osoba
    @GetMapping("/{index}")
    public String showPerson(@PathVariable int index, Model model) {
        try {
            model.addAttribute("person", personService.getPerson(index));
            model.addAttribute("index", index);
            return "person-details";
        } catch (PersonNotFoundException e) {
            return "error-404";
        }
    }

    // formularz dodawania
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    // obsługa POST z formularza
    @PostMapping
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}
