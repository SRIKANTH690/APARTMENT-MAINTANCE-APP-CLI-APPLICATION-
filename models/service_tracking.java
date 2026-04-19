package models;

public class service_tracking {
    private int track_id;
    private String status ;
     private String stime;
     private String etime;

    public service_tracking(){

    }
    public service_tracking(int track_id , String status ,String stime , String etime){
        this.track_id = track_id;
        this.status = status ;
        this. stime = stime ; 
        this. etime = etime;
    }

    public int gettrackid(){
        return track_id ; 
    }
    public String getstatus(){
        return status;
    }
    public String getstime(){
        return stime;
    }
    public String getetime(){
        return etime;
    }
}
