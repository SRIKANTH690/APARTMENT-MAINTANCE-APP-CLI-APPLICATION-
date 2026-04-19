package models;

public class category {
    private int cat_id;
    private String service_type;


    public category(){

    }
    public category(int cat_id , String service_type){
        this.cat_id = cat_id ; 
        this.service_type = service_type;
    }
    

    public int getcid(){
        return cat_id;
    }
    public String getstype(){
        return service_type;
    }
    
}
