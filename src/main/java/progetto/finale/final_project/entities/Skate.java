package progetto.finale.final_project.entities;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table( name = "skates" )
public class Skate {
    
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;

    @ManyToOne
    @JoinColumn( name = "brand_id" , nullable = false)
    private Brand brand;

    @ManyToMany
    @JoinTable( 
        name = "extra_skate",
        joinColumns = @JoinColumn (name="skate_id"),
        inverseJoinColumns = @JoinColumn(name="extra_id") 
    )
    @JsonBackReference
    private List<Extra> extras;

    @NotBlank( message = "Name cannot be blank, null or empty")
    private String name;

    @NotNull( message = "Price cannot be null" )
    @DecimalMin( value = "0.00" , message="Price cannot be less than 0.00")
    private BigDecimal price;

    @Lob
    private String description;

    private float width;
    private String image;

    //GETTERS

    public List<Extra> getExtras(){
        return this.extras;
    }

    public Brand getBrand(){
        return this.brand;
    }

    public Long getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public BigDecimal getPrice(){
        return this.price;
    }

    public String getDescription(){
        return this.description;
    }

    public float getWidth(){
        return this.width;
    }

    public String getImage(){
        return this.image;
    }

    //SETTERS

    public void setExtras(List<Extra> extras){
        this.extras=extras;
    }

    public void setBrand(Brand brand){
        this.brand=brand;
    }

    public void setId(Long id){
        this.id=id;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setPrice(BigDecimal price){
        this.price=price;
    }

    public void setDescription(String description){
        this.description=description;
    }

    public void setWidth(float width){
        this.width=width;
    }

    public void setImage(String image){
        this.image=image;
    }

    //ALTRO

    @Override
    public String toString(){
        return String.format("%s",this.name);
    }

}
