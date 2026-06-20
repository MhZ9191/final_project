package progetto.finale.final_project.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import progetto.finale.final_project.entities.User;

public interface userRepo extends JpaRepository<User,Long>{
 
    Optional<User> findByUsername(String username);
    
}
