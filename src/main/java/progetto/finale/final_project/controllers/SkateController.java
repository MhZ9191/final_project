package progetto.finale.final_project.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.validation.Valid;
import progetto.finale.final_project.entities.Skate;
import progetto.finale.final_project.services.skateService;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
@RequestMapping("/")
public class SkateController {
    
    @Autowired
    private skateService service;


    @GetMapping
    public String index(@RequestParam(required = false) String sort,Model model) {
        // if(sort!=null){
        //     model.addAttribute("skates",service.findAll(sort));
        // }else{
        //     model.addAttribute("skates",service.findAll());
        // }
        model.addAttribute("skates", sort!=null ? service.findAll(sort) : service.findAll());
        return "skate/index";
    }
    
    @GetMapping("/{id}/detail")
    public String show(@PathVariable Long id,Model model) {

        if(service.findById(id).isPresent()){
            model.addAttribute("skate", service.getById(id));
        }

        return "skate/detail";
    }
    
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("extras",service.findAllExtra());
        model.addAttribute("brands", service.findAllBrands());
        model.addAttribute("skate", new Skate());
        return "skate/cre-dit";
    }
    
    @PostMapping("/create")
    public String store(@Valid @ModelAttribute Skate newSkate, BindingResult bindingResult,Model model) {
        
        if(bindingResult.hasErrors()){
            model.addAttribute("extras",service.findAllExtra());
            model.addAttribute("brands", service.findAllBrands());
            return "skate/cre-dit";
        }

        service.create(newSkate);
        return "redirect:/";
    }
    
    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id,Model model) {
        
        if(service.findById(id).isEmpty()){
            return "redirect:/";
        }

        model.addAttribute("extras",service.findAllExtra());
        model.addAttribute("brands", service.findAllBrands());
        model.addAttribute("skate",service.getById(id));
        model.addAttribute("edit",true);
        
        return "skate/cre-dit";
    }
    
    @PostMapping("/{id}/edit")
    public String update(@Valid @ModelAttribute Skate newSkate, BindingResult bindingResult, Model model) {
        
        if(bindingResult.hasErrors()){
            return "skate/cre-dit";
        }

        service.create(newSkate);
        return "redirect:/";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, Model model) {
        

        service.deleteById(id);
        return "redirect:/";
    }
    

}
