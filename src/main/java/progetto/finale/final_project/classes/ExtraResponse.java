package progetto.finale.final_project.classes;

import java.util.List;

import progetto.finale.final_project.entities.Extra;

public class ExtraResponse {
    
    private boolean success;
    private String message;
    private List<Extra> results;

    public ExtraResponse(boolean success,String message){
        this.success=success;
        this.message=message;
    }

    public ExtraResponse(boolean success,String message, List<Extra> results){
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

    public List<Extra> getResults(){
        return this.results;
    }

}
