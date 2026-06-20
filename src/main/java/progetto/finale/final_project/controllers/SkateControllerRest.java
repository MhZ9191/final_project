package progetto.finale.final_project.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import progetto.finale.final_project.classes.RestResponse;
import progetto.finale.final_project.services.skateServiceRest;



@RestController
@CrossOrigin
@RequestMapping("/api/skate/")
public class SkateControllerRest {
    
    @Autowired
    private skateServiceRest service;

    @GetMapping
    public RestResponse index() {
        RestResponse result = service.findAll();
        return result;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<RestResponse> show(@PathVariable Long id) {
        RestResponse result = service.getById(id);
        if(result.getSuccess()==false){
            return ResponseEntity.status(404).body(result);        
        }

        return ResponseEntity.status(200).body(result);
    }
    
    


}
