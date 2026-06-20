package progetto.finale.final_project.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import progetto.finale.final_project.entities.Brand;
import progetto.finale.final_project.entities.Extra;
import progetto.finale.final_project.entities.Skate;
import progetto.finale.final_project.repos.brandRepo;
import progetto.finale.final_project.repos.extraRepo;
import progetto.finale.final_project.repos.skateRepo;

@Service
public class skateService {
    
    @Autowired
    private skateRepo skateRepo;

    @Autowired
    private brandRepo brandRepo;

    @Autowired
    private extraRepo extraRepo;

    public List<Skate> findAll(){
        return skateRepo.findAll();
    }


    public List<Skate> findAll(String sort){
        return skateRepo.findAll(Sort.by(sort));
    }

    public Optional<Skate> findById(Long id){
        return skateRepo.findById(id);
    }

    public Skate getById(Long id){
        Skate skate = skateRepo.findById(id).get();
        return skate;
        
    }

    public List<Brand> findAllBrands(){
        return brandRepo.findAll();
    }

    public List<Extra> findAllExtra(){
        return extraRepo.findAll();
    }

    public void create(Skate skate){
        skateRepo.save(skate);
    }

    public void deleteById(long id){
        skateRepo.deleteById(id);
    }

}
