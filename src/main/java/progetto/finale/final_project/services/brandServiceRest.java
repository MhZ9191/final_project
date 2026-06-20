package progetto.finale.final_project.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import progetto.finale.final_project.classes.BrandResponse;
import progetto.finale.final_project.entities.Brand;
import progetto.finale.final_project.repos.brandRepo;

@Service
public class brandServiceRest {

    @Autowired
    private brandRepo repo;

    public BrandResponse findAll(){
        List<Brand> brands = repo.findAll();
        if(brands.size()>0){
            return new BrandResponse(true, "OK",brands);
        }

        return new BrandResponse(true, "Non ci sono brand");

    }

    public BrandResponse findOnlyName(){
        List<String> brands = repo.findOnlyName();
        if(brands.size()>0){
            return new BrandResponse(true, "OK",brands);
        }

        return new BrandResponse(true, "Non ci sono brand");
    }

    public BrandResponse findTop7(){
        List<String> brands = repo.findTop7();
        if(brands.size()>0){
            return new BrandResponse(true, "OK",brands);
        }

        return new BrandResponse(true, "Non ci sono brand");
    }

    public Optional<Brand> findById(Long id){
        Optional<Brand> brand = repo.findById(id);
        return brand;
    }

    public BrandResponse getById(Long id){
        Optional<Brand> brand = findById(id);

        if(brand.isEmpty()){
            return new BrandResponse(false, "Not Found");
        }else{
            return new BrandResponse(true, "OK", List.of(brand.get()));
        }

    }

}
