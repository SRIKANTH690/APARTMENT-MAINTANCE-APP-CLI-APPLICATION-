package models;

public class review {
    private int review_id;
    private int  rating ;
    
    public review(){

    }
    public review(int review_id ,int rating){
        this.review_id = review_id;
        this.rating  = rating;
    }
    public int getrid(){
        return review_id;
    }
    public int  getrating(){
        return  rating;
    }
}
