package progetto.finale.final_project.classes;

import java.util.List;

import progetto.finale.final_project.entities.Brand;

public class BrandResponse {
    
    private boolean success;
    private String message;
    private List<?> results;

    public BrandResponse(boolean success,String message){
        this.success=success;
        this.message=message;
    }

    public BrandResponse(boolean success,String message,List<?> results){
        this.success=success;
        this.message=message;
        this.results=results;
    }


    public boolean getSuccess(){
        return this.success;
    }

    public String getMessage(){
        return this.message;
    }

    public List<?> getResults(){
        return this.results;
    }

}
