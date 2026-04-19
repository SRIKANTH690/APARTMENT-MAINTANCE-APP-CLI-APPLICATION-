package models;

public class service_request {
    private int ser_id;
    private int res_id;
    private int cat_id;
    private int worker_id;
    private String ser_type;
    private String request_time;

    public service_request() {}

    public service_request(int ser_id, int res_id, int cat_id, int worker_id,
                           String ser_type, String request_time) {
        this.ser_id = ser_id;
        this.res_id = res_id;
        this.cat_id = cat_id;
        this.worker_id = worker_id;
        this.ser_type = ser_type;
        this.request_time = request_time;
    }

    public int getserid() { return ser_id; }
    public int getresid() { return res_id; }
    public int getcatid() { return cat_id; }
    public int getworkerid() { return worker_id; }
    public String getsertype() { return ser_type; }
    public String getr_time() { return request_time; }
}