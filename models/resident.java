package models;

public class resident {
    private int res_id;
    private String r_name;
    private String r_phone;
    private int roomno;

    public resident() {}

    public resident(int res_id, String r_name, String r_phone, int roomno) {
        this.res_id = res_id;
        this.r_name = r_name;
        this.r_phone = r_phone;
        this.roomno = roomno;
    }

    public int getres_id() {
        return res_id;
    }

    public String getr_name() {
        return r_name;
    }

    public String getr_phone() {
        return r_phone;
    }

    public int getroomno() {
        return roomno;
    }
}