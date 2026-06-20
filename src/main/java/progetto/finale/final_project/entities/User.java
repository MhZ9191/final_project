package progetto.finale.final_project.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table( name = "users" )
public class User {
    
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn( name = "role_id" , nullable = false )
    @JsonBackReference
    private Role role;

    @NotBlank( message = "username cannot be blank, empty or null" )
    @Size( min = 4 , max = 20 , message = "username must be between 4 and 20 characters" )
    private String username;

    @NotBlank( message = "password cannot be blank, empty or null" )
    @Size( min = 60, max = 60)
    private String password;

    @Column( name = "created_at" , insertable = false , updatable = false)
    private LocalDate createdAt;

    //GETTERS

    public Role getRole(){
        return this.role;
    }

    public Long getId(){
        return this.id;
    }

    public String getUsername(){
        return this.username;
    }

    public String getPassword(){
        return this.password;
    }

    public LocalDate getCreatedAt(){
        return this.createdAt;
    }

    //SETTERS

    public void setRole(Role role){
        this.role=role;
    }

    public void setId(Long id){
        this.id=id;
    }

    public void setUsername(String username){
        this.username=username;
    }

    public void setPassword(String password){
        this.password=password;
    }

    public void setCreatedAt(LocalDate createdAt){
        this.createdAt=createdAt;
    }

    //ALTRO

    @Override
    public String toString(){
        return String.format("%s",this.username);
    }

}
