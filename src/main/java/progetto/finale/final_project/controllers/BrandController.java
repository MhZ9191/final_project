package progetto.finale.final_project.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.validation.Valid;
import progetto.finale.final_project.entities.Brand;
import progetto.finale.final_project.services.brandService;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
@RequestMapping("/brand")
public class BrandController {

    @Autowired
    private brandService service;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("brands",service.findAll());
        return "brand/index";
    }
    
    @GetMapping("/{id}/detail")
    public String show(@PathVariable Long id,Model model) {
        if(service.findById(id).isEmpty()){
            return "redirect:/brand";
        }
        model.addAttribute("brand",service.getById(id));
        return "brand/detail";
    }
    

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("brand",new Brand());
        return "brand/cre-dit";
    }
    
    @PostMapping("/create")
    public String store(@Valid @ModelAttribute Brand newBrand, BindingResult bindingResult, Model model) {
        
        if(bindingResult.hasErrors()){
            return "brand/cre-dit";
        }

        service.create(newBrand);

        return "redirect:/brand";
    }
    
    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        if(service.findById(id).isEmpty()){
            return "redirect:/brand";
        }
        model.addAttribute("brand",service.getById(id));
        model.addAttribute("edit",true);
        return "brand/cre-dit";
    }
    
    @PostMapping("/{id}/edit")
    public String update(@Valid @ModelAttribute Brand newBrand, BindingResult bindingResult, Model model) {

        if(bindingResult.hasErrors()){
            return "brand/cre-dit";
        }

        service.create(newBrand);

        return "redirect:/brand";
    }
    

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/brand";
    }
        
    

}
