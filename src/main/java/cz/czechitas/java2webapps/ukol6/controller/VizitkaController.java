package cz.czechitas.java2webapps.ukol6.controller;


import cz.czechitas.java2webapps.ukol6.entity.Vizitka;
import cz.czechitas.java2webapps.ukol6.service.VizitkaService;
import jakarta.validation.Valid;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;
import cz.czechitas.java2webapps.ukol6.repository.VizitkaRepository;

import java.util.Optional;

@Controller
public class VizitkaController {

    private final VizitkaRepository vizitkaRepository;


    public VizitkaController(VizitkaRepository vizitkaRepository) {
        this.vizitkaRepository = vizitkaRepository;
    }

    //  private final VizitkaService servisa;

    //  public VizitkaController(VizitkaService servisa) {
    //this.servisa =servisa;


    @InitBinder
    public void nullStringBinding(WebDataBinder binder) {
        //prázdné textové řetězce nahradit null hodnotou
        binder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
    }

    @GetMapping("/")
    public ModelAndView seznam() {

        return new ModelAndView("seznam")
                .addObject("seznamVizitek", vizitkaRepository.findAll());
    }

    @GetMapping("/{id:[0-9]+}")
    public ModelAndView detail(@PathVariable int id) {
        Optional<Vizitka> vizitka = vizitkaRepository.findById(id);
        if (vizitka.isPresent()) {


            ModelAndView modelAndView = new ModelAndView("vizitka");
            modelAndView.addObject("vizitka", vizitka.get());


            return modelAndView;

        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/nova")                //vytvoří nový formulář
    public ModelAndView nova() {
        return new ModelAndView("formular")
                .addObject("vizitka", new Vizitka());
    }

    @PostMapping("/nova")               //přídá novou soobu
    public String pridat(@ModelAttribute("vizitka") @Valid Vizitka vizitka, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "formular";
        }
        vizitka.setId(null);
        vizitkaRepository.save(vizitka);
        return "redirect:/";

    }


}


