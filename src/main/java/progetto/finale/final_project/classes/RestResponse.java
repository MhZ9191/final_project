package progetto.finale.final_project.classes;

import java.util.List;

import progetto.finale.final_project.entities.Skate;

public class RestResponse {
    
    private boolean success;
    private String message;
    private List<Skate> results;


    public RestResponse(boolean success,String message, List<Skate> results){
        this.success=success;
        this.message=message;
        this.results=results;
    }

    public RestResponse(boolean success,String message){
        this.success=success;
        this.message=message;
    }


    //GETTERS


    public boolean getSuccess(){
        return this.success;
    }

    public List<Skate> getResults(){
        return this.results;
    }

    public String getMessage(){
        return this.message;
    }

}
