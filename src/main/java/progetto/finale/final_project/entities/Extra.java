package progetto.finale.final_project.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table( name = "extras" )
public class Extra {
    
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Name cannot be null, empty or blank!")
    private String name;

    @ManyToMany( mappedBy = "extras" )
    private List<Skate> skates;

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

    //ALTRO

    @Override
    public String toString(){
        return String.format("%s",this.name);
    }

}
