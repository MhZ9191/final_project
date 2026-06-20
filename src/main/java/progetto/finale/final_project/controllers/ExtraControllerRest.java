package progetto.finale.final_project.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import progetto.finale.final_project.classes.ExtraResponse;
import progetto.finale.final_project.services.extraServiceRest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@CrossOrigin
@RequestMapping("/api/extra")
public class ExtraControllerRest {
    
    @Autowired
    private extraServiceRest service;

    @GetMapping
    public ExtraResponse index() {
        ExtraResponse response = service.findAll();
        return response;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ExtraResponse> show(@PathVariable Long id) {

        ExtraResponse response = service.getById(id);

        if(!response.getSuccess()){
            return ResponseEntity.status(404).body(response);
        }

        return ResponseEntity.status(200).body(response);
    }
    

}
