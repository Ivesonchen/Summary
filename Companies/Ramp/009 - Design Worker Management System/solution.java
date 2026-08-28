import java.util.*;
import java.math.*;

class Worker {
    String position;
    int compensation;
    int enterTime;
    int totalWorkTime;
    boolean isInOffice;

    Worker(String position, int compensation) {
        this.position = position;
        this.compensation = compensation;
        this.enterTime = -1; // Use -1 to indicate not in office
        this.totalWorkTime = 0; // Start with 0 work time
        this.isInOffice = false;
    }
}

class OfficeManager {
    private Map<String, Worker> workers;

    public OfficeManager() {
        workers = new HashMap<>();
    }

    public boolean addWorker(String workerId, String position, int compensation) {
        if (workers.containsKey(workerId)) {
            return false;
        } else {
            workers.put(workerId, new Worker(position, compensation));
            return true;
        }
    }

    public String registerWorker(String workerId, int timestamp) {
        Worker worker = workers.get(workerId);
        if (worker == null) {
            return "invalid_request";
        }

        if (!worker.isInOffice) { // Worker is entering the office
            worker.enterTime = timestamp;
            worker.isInOffice = true;
            return "registered";
        } else { // Worker is leaving the office
            int timeSpent = timestamp - worker.enterTime;
            worker.totalWorkTime += timeSpent;
            worker.isInOffice = false; // Worker has left the office
            return "registered";
        }
    }

    public int get(String workerId) {
        Worker worker = workers.get(workerId);
        if (worker == null) {
            return -1; // Worker does not exist
        } else {
            return worker.totalWorkTime;
        }
    }
}
