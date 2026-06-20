package progetto.finale.final_project.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import progetto.finale.final_project.classes.BrandResponse;
import progetto.finale.final_project.services.brandServiceRest;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@CrossOrigin
@RequestMapping("/api/brand")
public class BrandControllerRest {
 
    @Autowired
    private brandServiceRest service;

    @GetMapping
    public BrandResponse index(@RequestParam(required = false) String name) {
        BrandResponse response;
        if(name!=null && name.equals("true")){
            response = service.findTop7();
        }else{
            response = service.findAll();
        }
        return response;
    }
    
    

    @GetMapping("/{id}")
    public ResponseEntity<BrandResponse> show(@PathVariable Long id) {
        BrandResponse brand = service.getById(id);
        
        if(!brand.getSuccess()){
            return ResponseEntity.status(404).body(brand);
        }

        return ResponseEntity.status(200).body(brand);
    }

    
}
