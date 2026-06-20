package progetto.finale.final_project.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import progetto.finale.final_project.entities.Brand;
import progetto.finale.final_project.repos.brandRepo;

@Service
public class brandService {
    
    @Autowired
    private brandRepo brandRepo;

    public List<Brand> findAll(){
        return brandRepo.findAll();
    }

    public Optional<Brand> findById(Long id){
        return brandRepo.findById(id);
    }

    public Brand getById(Long id){
        return brandRepo.findById(id).get();
    }

    public void create(Brand brand){
        brandRepo.save(brand);
    }

    public void deleteById(Long id){
        brandRepo.deleteById(id);
    }

}
