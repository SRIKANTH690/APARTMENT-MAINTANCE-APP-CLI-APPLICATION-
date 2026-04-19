package services;

import java.util.ArrayList;
import models.*;

public class maintainservices {

    ArrayList<resident> res = new ArrayList<>();
    ArrayList<worker> work = new ArrayList<>();
    ArrayList<service_request> requests = new ArrayList<>();
    ArrayList<service_tracking> tracking = new ArrayList<>();
    ArrayList<review> review = new ArrayList<>();

    public void addresident(resident r) {
        res.add(r);
        System.out.println("Resident added!");
    }

    public void addworker(worker w) {
        work.add(w);
        System.out.println("Worker added!");
    }

    public void requestService(service_request req) {

        boolean workerFound = false;

        for (worker w : work) {
            if (w.isAvailable()) {

                req = new service_request(
                        req.getserid(),
                        req.getresid(),
                        req.getcatid(),
                        w.getwid(),
req.getsertype(),req.getr_time()
                );

                w.setAvailable(false);

                requests.add(req);

                tracking.add(new service_tracking(req.getserid(),"Pending",req.getr_time(),"-"));

                System.out.println("Service Requested! Worker ID: " + w.getwid());
                workerFound = true;
                break;
            }
        }

        if (!workerFound) {
            System.out.println("No worker available!");
        }
    }

    public void tracking(int id) {
        for (service_tracking track : tracking) {
            if (track.gettrackid() == id) {
                System.out.println("Status: " + track.getstatus());
                return;
            }
        }
        System.out.println("Service not found");
    }

    public void completeService(int id, String endTime) {
        for (int i = 0; i < tracking.size(); i++) {
            service_tracking t = tracking.get(i);

            if (t.gettrackid() == id) {
                tracking.set(i, new service_tracking(
                        id,
                        "Completed",
                        t.getstime(),
                        endTime
                ));
                System.out.println("Service Completed!");
                return;
            }
        }
    }

    public void addReview(review r) {
        review.add(r);
        System.out.println("Review added!");
    }

    public void showCompleted() {
        for (service_tracking t : tracking) {
            if (t.getstatus().equals("Completed")) {
                System.out.println("Service ID: " + t.gettrackid());
            }
        }
    }
}