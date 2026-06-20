package progetto.finale.final_project.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import progetto.finale.final_project.entities.Extra;
import progetto.finale.final_project.repos.extraRepo;

@Service
public class extraService {

    @Autowired
    private extraRepo extraRepo;

    public List<Extra> findAll(){
        return extraRepo.findAll();
    }

    public Optional<Extra> findById(Long id){
        return extraRepo.findById(id);
    }

    public Extra getById(Long id){
        return extraRepo.findById(id).get();
    }

    public void create(Extra extra){
        extraRepo.save(extra);
    }

    public void deleteById(Long id){
        extraRepo.deleteById(id);
    }

}
