package models;

public class worker {

    private int worker_id;
    private String w_name;
    private String w_phone;
 
    private String w_status;
       private String w_skill;
    private boolean available = true;

    public worker() {
    }

    public worker(int worker_id, String w_name, String w_phone, String w_status , String w_skill) {
        this.worker_id = worker_id;
        this.w_name = w_name;
        this.w_phone = w_phone;
        this.w_status = w_status;
        this.w_skill = w_skill;
        this.available = true;
    }

    public int getwid() {
        return worker_id;
    }

    public String getwname() {
        return w_name;
    }

    public String getwphone() {
        return w_phone;
    }

    public String getwskill() {
        return w_skill;
    }
    public String getwstatus() {
    return w_status;
}

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}