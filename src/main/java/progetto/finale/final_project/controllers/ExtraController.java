package progetto.finale.final_project.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import progetto.finale.final_project.entities.Extra;
import progetto.finale.final_project.services.extraService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequestMapping("/extra")
public class ExtraController {

    @Autowired
    private extraService service;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("extras",service.findAll());
        return "extra/index";
    }
    
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("extra",new Extra());
        return "extra/cre-dit";
    }
    
    @PostMapping("/create")
    public String store(@Valid @ModelAttribute Extra newExtra, BindingResult bindingResult, Model model) {

        if(bindingResult.hasErrors()){
            return "extra/cre-dit";
        }

        service.create(newExtra);
        return "redirect:/extra";
    }
    
    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id,Model model) {
        if(service.findById(id).isEmpty()){
            return "redirect:/extra";
        }
        model.addAttribute("extra",service.getById(id));
        model.addAttribute("edit",true);
        return "extra/cre-dit";
    }

    @PostMapping("/{id}/edit")
    public String update(@Valid @ModelAttribute Extra newExtra, BindingResult bindingResult, Model model) {
        
        if(bindingResult.hasErrors()){
            return "extra/cre-dit";
        }

        service.create(newExtra);

        return "redirect:/extra";
    }
    
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {

        service.deleteById(id);

        return "redirect:/extra";
    }
    


}
