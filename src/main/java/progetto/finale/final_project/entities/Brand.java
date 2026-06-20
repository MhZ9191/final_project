package progetto.finale.final_project.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table( name = "brands" )
public class Brand {
    
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank( message = "Name cannot be blank, null or empty" )
    @Column( unique = true )
    private String name;

    @OneToMany( mappedBy = "brand" )
    @JsonIgnore
    private List<Skate> skates;

    @Lob
    private String description;

    //GETTERS

    public List<Skate> getSkates(){
        return this.skates;
    }

    public Long getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getDescription(){
        return this.description;
    }

    

    //SETTERS

    public void setSkates(List<Skate> skates){
        this.skates=skates;
    }

    public void setId(Long id){
        this.id=id;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setDescription(String description){
        this.description=description;
    }

    //ALTRO

}
