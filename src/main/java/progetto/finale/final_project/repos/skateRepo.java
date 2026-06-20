package progetto.finale.final_project.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import progetto.finale.final_project.entities.Brand;
import progetto.finale.final_project.entities.Skate;

public interface skateRepo extends JpaRepository<Skate,Long>{
    


}
