package progetto.finale.final_project.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table( name = "roles" )
public class Role {
    
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank( message = "role cannot be blank, empty or null" )
    private String role;

    @OneToMany( mappedBy = "role" )
    private List<User> users;

    //GETTERS

    public List<User> getUsers(){
        return this.users;
    }

    public Long getId(){
        return this.id;
    }

    public String getRole(){
        return this.role;
    }

    //SETTERS

    public void setUsers(List<User> users){
        this.users=users;
    }

    public void setId(Long id){
        this.id=id;
    }

    public void setRole(String role){
        this.role=role;
    }

    //ALTRO

}
