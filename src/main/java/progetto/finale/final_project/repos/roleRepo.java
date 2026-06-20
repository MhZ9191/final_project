package progetto.finale.final_project.repos;


import org.springframework.data.jpa.repository.JpaRepository;

import progetto.finale.final_project.entities.Role;

public interface roleRepo extends JpaRepository<Role,Long>{
    
}
