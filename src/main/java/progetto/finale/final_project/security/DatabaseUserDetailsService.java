package progetto.finale.final_project.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import progetto.finale.final_project.entities.User;
import progetto.finale.final_project.repos.userRepo;

@Service
public class DatabaseUserDetailsService implements UserDetailsService{
    
    @Autowired
    private userRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        Optional<User> user = userRepo.findByUsername(username);
        
        if(user.isPresent()){
            return new DatabaseUserDetails(user.get());
        }else{
            throw new UsernameNotFoundException("Username not found");
        }

    }

}
