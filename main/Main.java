package main;

import java.util.*;
import models.*;
import services.maintainservices;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        maintainservices m = new maintainservices();

        while (true) {
            System.out.println("\n========= Maintenance Service App ========");
            System.out.println("1.Add Resident");
            System.out.println("2.Add Worker");
            System.out.println("3.Request Service");
            System.out.println("4.Track Service");
            System.out.println("5.Complete Service");
            System.out.println("6.Show Co pleted Services");
            System.out.println("7.Add Review");
            System.out.println("8.Exit");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();
            sc.nextLine(); // FIX

            switch (ch) {

                case 1:
                    System.out.print("Resident Id: ");
                    int rid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String rname = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Room No: ");
                    int rno = sc.nextInt();

                    m.addresident(new resident(rid, rname, phone, rno));
                    break;

                case 2:
                    System.out.print("Worker Id: ");
                    int wid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String wname = sc.nextLine();

                    System.out.print("Phone: ");
                    String wphone = sc.nextLine();

                    System.out.print("Status: ");
                    String wstatus = sc.nextLine();

                    System.out.print("Skill: ");
                    String skill = sc.nextLine();

                    m.addworker(new worker(wid, wname, wphone, wstatus, skill));
                    break;

                case 3:
                    System.out.print("Service ID: ");
                    int sid = sc.nextInt();

                    System.out.print("Resident ID: ");
                    int resid = sc.nextInt();

                    System.out.print("Category ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Service Type: ");
                    String type = sc.nextLine();

                    System.out.print("Time: ");
                    String time = sc.nextLine();

                    m.requestService(new service_request(
                            sid, resid, cid, 0, type, time
                    ));
                    break;

                case 4:
                    System.out.print("Service ID: ");
                    int tsid = sc.nextInt();
                    m.tracking(tsid);
                    break;

                case 5:
                    System.out.print("Service ID: ");
                    int csid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("End Time: ");
                    String etime = sc.nextLine();

                    m.completeService(csid, etime);
                    break;

                case 6:
                    m.showCompleted();
                    break;

                case 7:
                    System.out.print("Review ID: ");
                    int reid = sc.nextInt();

                    System.out.print("Rating: ");
                    int rating = sc.nextInt();

                    m.addReview(new review(reid, rating));
                    break;

                case 8:
                    System.out.println("Exited");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}