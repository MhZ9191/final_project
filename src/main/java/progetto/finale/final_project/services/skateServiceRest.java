package progetto.finale.final_project.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import progetto.finale.final_project.classes.RestResponse;
import progetto.finale.final_project.entities.Skate;
import progetto.finale.final_project.repos.skateRepo;

@Service
public class skateServiceRest {
    
    @Autowired
    private skateRepo skateRepo;


    public RestResponse findAll(){
        List<Skate> skates = skateRepo.findAll();
        if(skates.size()>0){
            return new RestResponse(true,"OK" ,skates);
        }else{
            return new RestResponse(true,"Nessuno skate trovato",skates );
        }
    }

    public Optional<Skate> findById(Long id){
        Optional<Skate> skate = skateRepo.findById(id);
        return skate;
    }

    public RestResponse getById(Long id){

        Optional<Skate> skate = findById(id);

        if(skate.isEmpty()){
            return new RestResponse(false,"Not Found");
        }
        List<Skate> skates = List.of(skate.get());
        return new RestResponse(true,"OK",skates);
    }


}
