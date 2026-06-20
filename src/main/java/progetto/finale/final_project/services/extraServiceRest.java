package progetto.finale.final_project.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import progetto.finale.final_project.classes.ExtraResponse;
import progetto.finale.final_project.entities.Extra;
import progetto.finale.final_project.repos.extraRepo;

@Service
public class extraServiceRest {
    
    @Autowired
    private extraRepo repo;

    public ExtraResponse findAll(){
        List<Extra> extras = repo.findAll();
        if(extras.size()>0){
            return new ExtraResponse(true,"OK",extras);
        }

        return new ExtraResponse(true, "Non sono presenti extra");
    }

    public Optional<Extra> findById(Long id){
        Optional<Extra> extra = repo.findById(id);
        return extra;
    }

    public ExtraResponse getById(Long id){
        Optional<Extra> extra = findById(id);
        if(extra.isEmpty()){
            return new ExtraResponse(false,"Not Found");
        }

        return new ExtraResponse(true,"OK",List.of(extra.get()));
    }


}
