package progetto.finale.final_project.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import progetto.finale.final_project.repos.userRepo;

@Service
public class userService {
    
    @Autowired
    private userRepo userRepo;

}
